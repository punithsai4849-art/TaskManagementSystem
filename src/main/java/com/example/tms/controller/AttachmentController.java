package com.example.tms.controller;

import java.io.InputStream;
import java.net.URL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.tms.entity.Attachment;
import com.example.tms.service.AttachmentService;
import org.apache.tomcat.util.http.fileupload.FileUploadException;


@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {
    @Autowired
    private AttachmentService attachmentService;

    @PostMapping("/uploadfile/{issueid}")
    public ResponseEntity<Attachment> uploadFile(@PathVariable Long issueId,@RequestParam MultipartFile file,@RequestParam String uploadBy){
        try {
            return ResponseEntity.ok(attachmentService.uploadFile(issueId, file, uploadBy));
        } catch (FileUploadException e) {
            // TODO Auto-generated catch block
            throw new RuntimeException("improper file upload");
        }
    }

    @GetMapping("/downloadFile/{id}")
    public ResponseEntity<Void> download(@PathVariable Long id){
        Attachment attachment= attachmentService.getFileById(id);
        return ResponseEntity.status(HttpStatus.FOUND).header(HttpHeaders.LOCATION,attachment.getStoragePath()).build();
    }

    @GetMapping("/downloadFile/stream/{id}")
    public ResponseEntity<Resource> downloadFileForSystem(@PathVariable Long id) throws Exception{
        Attachment attach=attachmentService.getFileById(id);
        URL url=new URL(attach.getStoragePath());
        InputStream is=url.openStream();
        InputStreamResource resource= new InputStreamResource(is);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_LOCATION, "attachment, filename"+attach.getFileName()+"/").contentType(MediaType.parseMediaType(attach.getContentType())).body(resource);
    }

    @DeleteMapping("/deleteFile/{id}")
    public ResponseEntity<String>deleteFile(@PathVariable Long id){
        try {
            attachmentService.deleteFile(id);
        } catch (FileUploadException e) {
            // TODO Auto-generated catch block
            throw new RuntimeException("file not found");
        }
        return ResponseEntity.ok("Attachment got deleted successfully");
    }
}
