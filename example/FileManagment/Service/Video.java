package org.example.FileManagment.Service;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Video {
    public void uploadVdo(String Url,int Vdoid){
        BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
        HikariConfig obj1= new HikariConfig();
        obj1.setJdbcUrl("JDBC:mysql://localhost:3306/FileStorage");
        obj1.setUsername("root");
        obj1.setPassword("root");
        try(HikariDataSource ds = new HikariDataSource(obj1);){
            Connection c = ds.getConnection();
            try{
                c.setAutoCommit(false);
                PreparedStatement ps = c.prepareStatement("insert into videos values(?,?)");
                FileInputStream io = new FileInputStream(Url);

                ps.setBlob(1, io);
                ps.setInt(2,Vdoid);
                ps.executeUpdate();
                c.commit();
                System.out.println("Video uploaded Successfully!");
                c.close();
                ds.close();
            }catch(Exception e){
                c.close();
                c.rollback();
                System.out.println(e.getMessage());
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void downloadVdo(int id,String location,String fileName){
        try {
            HikariConfig obj1 = new HikariConfig();
            obj1.setJdbcUrl("JDBC:mysql://localhost:3306/FileStorage");
            obj1.setUsername("root");
            obj1.setPassword("root");
            HikariDataSource ds = new HikariDataSource(obj1);
            Connection c = ds.getConnection();

            try {
                PreparedStatement pre = c.prepareStatement("select video_data from videos where id = ?");
                pre.setInt(1, id);
                ResultSet rs = pre.executeQuery();
                if (rs.next()) {
                    InputStream is = rs.getBinaryStream("video_data");
                    FileOutputStream fos = new FileOutputStream(location + "/" + fileName + ".mp4");
                    byte[] Byte = new byte[1024];
                    int bit = 0;
                    while ((bit = is.read(Byte)) != -1) {
                        fos.write(Byte, 0, bit);
                    }
                    fos.close();
                    is.close();
                    System.out.println("Download Successful!");
                    c.close();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("No video found!");
                c.close();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
