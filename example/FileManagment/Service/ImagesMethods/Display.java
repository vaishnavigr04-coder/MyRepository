package org.example.FileManagment.Service.ImagesMethods;

import com.sun.net.httpserver.HttpServer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

@Service
public class Display {
    public ResponseEntity<byte[]> display(int id,String as) throws Exception {
        Scanner s = new Scanner(System.in);

        Class.forName("com.mysql.cj.jdbc.Driver");
        String username = "root";
        String pw = "root";
        String url = "jdbc:mysql://localhost:3306/FileStorage";
        Connection c = DriverManager.getConnection(url, username, pw);


        PreparedStatement ps = c.prepareStatement("select image_data from images where  id = ?");
        ps.setInt(1, id);
        ResultSet r = ps.executeQuery();
        byte[] arr = null;
        if (r.next()) {
            arr = r.getBytes("image_data");
            r.close();
            s.close();
            c.close();
            System.out.println("Download Successful!");
            return ResponseEntity.ok().header("Content-Disposition",
                            "attachment; filename=\"" + as + ".jpg\"")
                    .header("Content-Type", "image/jpeg")
                    .body(arr);

        }else{
            r.close();
            s.close();
            c.close();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

    }
}
