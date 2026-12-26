package com.user;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddLogin")
public class AddLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}
		response.sendRedirect("LoginPage.jsp?logout");
	}

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String role = request.getParameter("roll");
		if (email == null || password == null || password.length() > 128) {
			response.sendRedirect("LoginPage.jsp?invalid");
			return;
		}

		boolean distributor = "Distribute".equals(role);
		if (!distributor && !"Admin".equals(role)) {
			response.sendRedirect("LoginPage.jsp?invalid");
			return;
		}

		String table = distributor ? "companyregistertbl" : "registertbl";
		String emailColumn = distributor ? "Cemail" : "Uemail";
		String passwordColumn = distributor ? "Cpassword" : "Upassword";
		String query = "SELECT " + passwordColumn + ", "
				+ (distributor ? "CMbNo, Cusername" : "UMbNo, Uusername")
				+ " FROM " + table + " WHERE " + emailColumn + " = ?";

		try (Connection connection = DBconn.conn();
				PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, email.trim());
			try (ResultSet result = statement.executeQuery()) {
				if (!result.next()) {
					response.sendRedirect("LoginPage.jsp?invalid");
					return;
				}

				String storedPassword = result.getString(passwordColumn);
				if (!PasswordUtil.verify(password, storedPassword)) {
					response.sendRedirect("LoginPage.jsp?invalid");
					return;
				}

				if (PasswordUtil.needsRehash(storedPassword)) {
					String update = "UPDATE " + table + " SET " + passwordColumn
							+ " = ? WHERE " + emailColumn + " = ? AND "
							+ passwordColumn + " = ?";
					try (PreparedStatement updateStatement = connection.prepareStatement(update)) {
						updateStatement.setString(1, PasswordUtil.hash(password));
						updateStatement.setString(2, email.trim());
						updateStatement.setString(3, storedPassword);
						updateStatement.executeUpdate();
					}
				}

				HttpSession previousSession = request.getSession(false);
				if (previousSession != null) {
					previousSession.invalidate();
				}
				HttpSession session = request.getSession(true);
				if (distributor) {
					session.setAttribute("Cuserid", email.trim());
					session.setAttribute("Cmobile", result.getString(2));
					session.setAttribute("Cusername", result.getString(3));
					response.sendRedirect("CHome.jsp?succ");
				} else {
					session.setAttribute("userid", email.trim());
					session.setAttribute("mobile", result.getString(2));
					session.setAttribute("Uusername", result.getString(3));
					response.sendRedirect("AdminHome.jsp?succ");
				}
			}
		} catch (GeneralSecurityException e) {
			log("Login failed because password verification could not be completed.", e);
			response.sendRedirect("LoginPage.jsp?error=database");
		} catch (Exception e) {
			log("Login failed because the database operation could not be completed.", e);
			response.sendRedirect("LoginPage.jsp?error=database");
		}
	}
}
