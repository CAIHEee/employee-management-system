package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.service.FileUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.CrossOrigin;
/**
 * 文件上传控制器
 */
@CrossOrigin
@RestController
@RequestMapping("/upload")
public class FileUploadController {

    @Autowired
    private FileUploadService fileUploadService;

    /**
     * 文件上传接口
     *
     * @param file 上传的文件
     * @return 文件访问URL
     */
    @PostMapping
    public Result<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String fileUrl = fileUploadService.uploadFile(file);
            return Result.success(fileUrl);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}