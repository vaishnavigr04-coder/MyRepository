package org.example.FileManagment.Service.PdfMethods;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Service
public class Download {
    public ResponseEntity<byte[]> downloadPDF(int Uid, String as) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/FileStorage", "root", "root");
        PreparedStatement ps = c.prepareStatement("select PDF_data from PDF where id = ?");
        ps.setInt(1, Uid);
        ResultSet rs = ps.executeQuery();
        byte[] arr = null;
        if (rs.next()) {
            int bit = 0;
            arr = rs.getBytes("PDF_data");
            rs.close();
            ps.close();
            c.close();
            System.out.println("PDF downloaded Successfully!");
        }
        return ResponseEntity.ok()
                .header("Content-Disposition",
                        "attachment; filename=\"" + as + ".pdf\"")
                .header("Content-Type", "application/pdf")
                .body(arr);
    }
}
