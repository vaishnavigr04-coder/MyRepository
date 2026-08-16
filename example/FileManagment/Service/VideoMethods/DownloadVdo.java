package org.example.FileManagment.Service.VideoMethods;

import com.sun.net.httpserver.HttpServer;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Service
public class DownloadVdo {
    public ResponseEntity<byte[]> downloadVdo(int id,String fileName) throws Exception {

        HikariConfig obj1 = new HikariConfig();
        String url = "JDBC:mysql://localhost:3306/FileStorage";
        String user = "root";
        String psw = "root";
        Connection c = DriverManager.getConnection(url,user,psw);
        PreparedStatement pre = c.prepareStatement("select video_data from videos where id = ?");
        pre.setInt(1, id);
        ResultSet rs = pre.executeQuery();
        byte[] Byte = null;
        if (rs.next()) {
            Byte = rs.getBytes("video_data");
            System.out.println("Download Successful!");
            c.close();
           return  ResponseEntity.ok().header("Content-Deposition").header("Content-Type","video/mp4").body(Byte);
        }else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Byte);
        }
    }
}
