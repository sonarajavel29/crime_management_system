package com.cms.utility;

import com.cms.exception.FileUploadException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
public class UploadUtility {

    public void validateEvidenceFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new FileUploadException("File not given");
        }

        String fileName = file.getOriginalFilename();

        List<String> allowedList = List.of(
                "png", "jpg", "jpeg",//image
                "mp4", "mov",//video
                "mp3",//audio
                "pdf", "doc", "docx"//document
        );

        String[] arr = fileName.split("\\.");

        if (arr.length != 2) {
            throw new FileUploadException("Invalid File Name");
        }

        String ext = arr[1].toLowerCase();

        if (!allowedList.contains(ext)) {
            throw new FileUploadException("Extension not allowed");
        }
    }
}