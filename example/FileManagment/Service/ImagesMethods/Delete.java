package org.example.FileManagment.Service.ImagesMethods;

import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@Service
public class Delete {
    public void deleteImg(int Uid){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String username = "root";
            String pw = "root";
            String url = "jdbc:mysql://localhost:3306/FileStorage";
            Connection c = DriverManager.getConnection(url, username, pw);
            try{

                PreparedStatement ps = c.prepareStatement("delete from images where  id = ?");
                ps.setInt(1,Uid);
                ps.execute();
                c.close();
                System.out.println("Image Deleted Successfully!");
            }catch(Exception e){
                System.out.println(e.getMessage());
                c.close();
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
