package com.user;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddRegister")
public class AddRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String username = trim(request.getParameter("username"));
		String email = trim(request.getParameter("email")).toLowerCase(Locale.ROOT);
		String password = request.getParameter("password");
		String mobile = trim(request.getParameter("MbNo"));
		String address = trim(request.getParameter("address"));
		String role = request.getParameter("roll");

		if (username.isEmpty() || email.isEmpty() || password == null
				|| password.length() < 8 || password.length() > 128
				|| mobile.isEmpty() || address.length() > 2000
				|| !("User".equals(role) || "Distribute".equals(role))) {
			response.sendRedirect("RegisterPage.jsp?invalid");
			return;
		}

		boolean distributor = "Distribute".equals(role);
		String emailColumn = distributor ? "Cemail" : "Uemail";
		String table = distributor ? "companyregistertbl" : "registertbl";
		String duplicateSql = "SELECT 1 FROM " + table + " WHERE " + emailColumn + " = ?";
		String insertSql = distributor
				? "INSERT INTO companyregistertbl (Cusername, Cemail, Cpassword, CMbNo, CAddress) VALUES (?, ?, ?, ?, ?)"
				: "INSERT INTO registertbl (Uusername, Uemail, Upassword, UMbNo, UAddress) VALUES (?, ?, ?, ?, ?)";

		try (Connection connection = DBconn.conn();
				PreparedStatement duplicateCheck = connection.prepareStatement(duplicateSql)) {
			duplicateCheck.setString(1, email);
			try (ResultSet result = duplicateCheck.executeQuery()) {
				if (result.next()) {
					response.sendRedirect("RegisterPage.jsp?invalid");
					return;
				}
			}

			String passwordHash = PasswordUtil.hash(password);
			try (PreparedStatement insert = connection.prepareStatement(insertSql)) {
				insert.setString(1, username);
				insert.setString(2, email);
				insert.setString(3, passwordHash);
				insert.setString(4, mobile);
				insert.setString(5, address);
				insert.executeUpdate();
			}
			response.sendRedirect("LoginPage.jsp?succ");
		} catch (GeneralSecurityException e) {
			log("Registration failed because password hashing could not be completed.", e);
			response.sendRedirect("RegisterPage.jsp?error=database");
		} catch (SQLException e) {
			if (e.getSQLState() != null && e.getSQLState().startsWith("23")) {
				response.sendRedirect("RegisterPage.jsp?invalid");
			} else {
				log("Registration failed because the database operation could not be completed.", e);
				response.sendRedirect("RegisterPage.jsp?error=database");
			}
		} catch (Exception e) {
			log("Registration failed because the database operation could not be completed.", e);
			response.sendRedirect("RegisterPage.jsp?error=database");
		}
	}

	private static String trim(String value) {
		return value == null ? "" : value.trim();
	}
}
