package org.example.FileManagment.Service.PdfMethods;
import jakarta.persistence.Id;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@Service
public class Upload {
    public void uploadPDF(MultipartFile path) throws Exception{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/FileStorage","root", "root");
            PreparedStatement ps = c.prepareStatement("insert into PDF (PDF_data) values(?)");
            System.out.println("NEW INSERT QUERY RUNNING");
            byte[] arr = path.getBytes();
            ps.setBytes(1,arr);
            ps.executeUpdate();
            System.out.println("PDF uploaded Successfully!");
            c.close();
    }
}
/*FileInputStream fis = new FileInputStream(path);
            int bit = 0;
            ByteArrayOutputStream Baos = new ByteArrayOutputStream();
            byte[] B_Arr = new byte[1024];
            while( (bit = fis.read(B_Arr)) !=-1){
                Baos.write(B_Arr,0,bit);
            }
            B_Arr = Baos.toByteArray();*/