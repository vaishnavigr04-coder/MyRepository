package org.example.FileManagment.Contoller;

import org.apache.coyote.Response;
import org.example.FileManagment.Service.PdfMethods.Download;
import org.example.FileManagment.Service.PdfMethods.Upload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/pdf")
public class PdfController {
    @Autowired
    Upload up;
    @Autowired
    Download down;

    @GetMapping("/{id}/{as}")
    public ResponseEntity<byte[]> downloadPDF(@PathVariable int id , @PathVariable String as) throws Exception {
        return down.downloadPDF(id, as);
    }

    @PostMapping
    public ResponseEntity<String> uploadPDF(@RequestParam("file") MultipartFile path) {
        try {
            up.uploadPDF(path);
            return ResponseEntity.ok("Successfull");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }


}
