package org.example.FileManagment.Service.VideoMethods;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Service
public class UplaodVdo {
    public void uploadVdo(MultipartFile path) throws Exception {
        BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
        String url = "JDBC:mysql://localhost:3306/FileStorage";
        String user = "root";
        String psw = "root";
        Connection c = DriverManager.getConnection(url, user, psw);
        PreparedStatement ps = c.prepareStatement("insert into videos (video_data) values(?)");
        System.out.println("NEW INSERT QUERY RUNNING");
        byte[] arr = path.getBytes();
        ps.setBytes(1, arr);
        ps.executeUpdate();
        System.out.println("Video uploaded Successfully!");
        c.close();
    }
}
