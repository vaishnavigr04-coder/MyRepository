package org.example.FileManagment.Service.ImagesMethods;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;


@Service
public class Insert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    public void UplaodImage(MultipartFile path) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Scanner sc = new Scanner(System.in);
            BufferedReader B_read = new BufferedReader(new InputStreamReader(System.in));
            String username = "root";
            String pw = "root";
            String url = "jdbc:mysql://localhost:3306/FileStorage";
            Connection c = DriverManager.getConnection(url, username, pw);
            try {
                PreparedStatement s = c.prepareStatement("insert into images values(?,?)");

                byte[] byteArr = path.getBytes();
                s.setBytes(1, byteArr);
                s.setInt(2, id);
                int row = s.executeUpdate();
                if (row > 0) {
                    System.out.println("Upload Successful!");
                } else {
                    System.out.println("Upload Failed!");
                }

            } catch (Exception e) {
                c.close();
                System.out.println(e.getMessage());
            }
            c.close();
        } catch (Exception e) {
            System.out.println("Connection failed!");
        }
    }
}