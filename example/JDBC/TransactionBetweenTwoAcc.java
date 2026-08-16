package org.example.JDBC;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.*;
import java.util.Scanner;
import java.util.logging.Logger;

public class TransactionBetweenTwoAcc {
    public void transferMoney(int amount,String Acc1,String Acc2){
        Scanner sc = new Scanner(System.in);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            HikariConfig obj = new HikariConfig();
            obj.setJdbcUrl("JDBC:mysql://localhost:3306/myaccount");
            obj.setUsername("root");
            obj.setPassword("root");
            HikariDataSource ds = new HikariDataSource(obj);
            Connection c = ds.getConnection();
            Savepoint saveP = null;
            try{
                c.setAutoCommit(false);
                CallableStatement cs = c.prepareCall("{call withDraw(?,?,?)}");
                cs.setInt(1,amount);
                cs.setString(2,Acc1);
                cs.setString(3,Acc2);
                saveP = c.setSavepoint();
                cs.execute();
                c.commit();
                System.out.println("Transaction Successful!");
            }catch(Exception e){
                System.out.println("Transaction Successful!");
                System.out.println(e.getMessage());
                c.rollback(saveP);
            }
            c.close();
            ds.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}