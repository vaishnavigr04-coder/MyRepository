package org.example.JDBC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class PreparedStatementExample {
    public void JDBCpreparedStatement() {
        try {
            Scanner sc = new Scanner(System.in);
            BufferedReader B_read = new BufferedReader(new InputStreamReader(System.in));
            String username = "root";
            String pw = "root";
            String url = "jdbc:mysql://localhost:3306/library";
            Class.forName("com.mysql.cj.jdbc.Driver");
            String sql = "insert into books values(? , ?)";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, pw);
            PreparedStatement s = c.prepareStatement(sql);
            try (s) {
                int id = sc.nextInt();
                String title = sc.next();
                s.setInt(1, id);
                s.setString(2, title);
                s.addBatch();
                int[] batch = s.executeBatch();
                System.out.print("Process Successful!");
            } catch (Exception e) {
                System.out.print("Process Unsuccessful!");
            }
        } catch (Exception e) {
            System.out.print("Process Unsuccessful!");
        }
    }
}
