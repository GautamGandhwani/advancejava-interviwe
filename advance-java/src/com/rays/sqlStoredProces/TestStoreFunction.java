package com.rays.sqlStoredProces;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class TestStoreFunction {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advance_java", "root", "root");

		CallableStatement call = conn.prepareCall("{? = CALL square(?)}");

		call.registerOutParameter(1, Types.INTEGER); // Parameter 2: Output

		call.setInt(2, 5); // Parameter 1: Input

		call.execute();

		System.out.println("Square: " + call.getInt(1));

	}
}