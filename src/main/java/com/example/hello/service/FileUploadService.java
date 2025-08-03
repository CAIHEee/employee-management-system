package com.example.hello.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * 文件上传服务接口
 */
public interface FileUploadService {

    /**
     * 上传文件到对象存储
     *
     * @param file 要上传的文件
     * @return 文件访问URL
     */
    String uploadFile(MultipartFile file);
}