package org.example.FileManagment.Contoller;
import org.example.FileManagment.Service.VideoMethods.DownloadVdo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.example.FileManagment.Service.VideoMethods.UplaodVdo;
@RestController
@RequestMapping("/video")
public class VideoController {
    @Autowired
    UplaodVdo up;
    @Autowired
    DownloadVdo down;

    @GetMapping("/{id}/{as}")
    public ResponseEntity<byte[]> downloadPDF(@PathVariable int id, @PathVariable String as) throws Exception {
        return down.downloadVdo(id, as);
    }

    @PostMapping
    public ResponseEntity<String> uploadPDF(@RequestParam("file") MultipartFile path) {
        try {
            up.uploadVdo(path);
            return ResponseEntity.ok("Successful");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
