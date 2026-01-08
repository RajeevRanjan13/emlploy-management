package com.employ_management.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/images")	
public class ImageController {
	
	 private static final String UPLOAD_DIR = "D:/07JAN/emlploy-management/uploads/";

	    @PostMapping("/upload")
	    public ResponseEntity<String> uploadImage(@RequestParam("image") MultipartFile file) {
	        if (file.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is empty");
	        }

	        try {
	            // Create upload directory if not exists
	            Path uploadPath = Paths.get(UPLOAD_DIR);
	            if (!Files.exists(uploadPath)) {
	                Files.createDirectories(uploadPath);
	            }

	            // Save file
	            Path filePath = uploadPath.resolve(file.getOriginalFilename());
	            file.transferTo(filePath.toFile());

	            return ResponseEntity.ok("File uploaded successfully: " + filePath.getFileName());
	        } catch (IOException e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload file");
	        }
	    }

}
