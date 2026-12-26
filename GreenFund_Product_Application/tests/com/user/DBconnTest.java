package com.user;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBconnTest {
	public static void main(String[] args) throws Exception {
		try (Connection connection = DBconn.conn();
				Statement statement = connection.createStatement();
				ResultSet result = statement.executeQuery(
						"SELECT COUNT(*) FROM registertbl")) {
			if (!result.next()) {
				throw new AssertionError("The registration table query returned no result.");
			}
			System.out.println("Database connection test passed.");
		}
	}
}
