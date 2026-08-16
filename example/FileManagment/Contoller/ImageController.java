package org.example.FileManagment.Contoller;


import org.example.FileManagment.Service.ImagesMethods.Delete;
import org.example.FileManagment.Service.ImagesMethods.Display;
import org.example.FileManagment.Service.ImagesMethods.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;



@RestController
@RequestMapping("/images")
public class ImageController {

    @Autowired
    private Insert ins;
    @Autowired
    private Delete del;
    @Autowired
    private Display dis;

    @PostMapping
    public void postImg(@RequestParam("file") MultipartFile path){
        ins.UplaodImage(path);
    }

    @GetMapping("/{id}/{as}")
    public ResponseEntity<byte[]> ShowImg(@PathVariable int id , @PathVariable String as) throws Exception {
        return dis.display(id, as);
    }

    @DeleteMapping("/{id}")
    public void DeleteImg(@PathVariable int id){
        del.deleteImg(id);
    }
}
