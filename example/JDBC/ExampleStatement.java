package org.example.JDBC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;
import java.sql.Statement;
public class ExampleStatement {
    public void JBBCstatement(){
        Scanner sc = new Scanner(System.in);
        BufferedReader B_read = new BufferedReader(new InputStreamReader(System.in));
        String username = "root";
        String pw = "root";
        String url = "jdbc:mysql://localhost:3306/library";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String Url = "JDBC:mysql://localhost:3306/grocery";
            Connection c = DriverManager.getConnection(Url, username,pw);
            try (Statement s = c.createStatement()) {
                while(true) {
                    System.out.println("Enter a name,quantity:");
                    String Uname = sc.next();
                    if(Uname.equals("exit")){
                        break;
                    }
                    int Uquantity = sc.nextInt();
                    int Uprice = Uquantity * 7;
                    s.addBatch("insert into vegFru values('" + Uname + "', " + Uquantity + ", " + Uprice + ")");
                }
                int[] batch = s.executeBatch();
                System.out.println("Process was Successful!");
                c.commit();
            } catch (Exception e) {
                c.rollback();
                System.out.println("Process was Unsuccessful!");
                System.out.print(e.getMessage());
            }
        }catch(Exception e){
            System.out.print(e.getMessage());
        }
    }
}
