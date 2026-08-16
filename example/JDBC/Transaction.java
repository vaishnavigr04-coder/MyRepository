package org.example.JDBC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Transaction {
    public void withDrawl(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Scanner sc = new Scanner(System.in);
            BufferedReader B_read = new BufferedReader(new InputStreamReader(System.in));
            String username = "root";
            String pw = "root";
            String url = "jdbc:mysql://localhost:3306/myaccount";
            Connection c = DriverManager.getConnection(url, username, pw);
            try {
                String sql = "call withDraw(?)";
                PreparedStatement s = c.prepareStatement(sql);
                c.setAutoCommit(false);
                System.out.println("Enter amount:");
                int user_amount = sc.nextInt();
                s.setInt(1, user_amount);
                s.executeUpdate();
                c.commit();
                System.out.println("With Drawl Successful!");
            } catch (Exception e) {
                System.out.println("With Drawl Unsuccessful!");
                c.rollback();
                System.out.println(e.getMessage());
            }
        }catch(Exception e){
            System.out.println("With Drawl Unsuccessful!");
        }
    }
}
