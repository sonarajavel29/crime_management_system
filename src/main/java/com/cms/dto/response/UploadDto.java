package com.cms.dto.response;

public record UploadDto(
        long evidenceId,
        String filePath,
        String fileName,
        String message
) {}