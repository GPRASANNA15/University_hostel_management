package com.college.hostelmanagement.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileUploadUtil {

    public static List<String> saveFiles(String uploadDir, MultipartFile[] files) throws IOException {
        System.out.println("UPLOAD DIR (saveFiles): " + new File(uploadDir).getAbsolutePath());
        List<String> filePaths = new ArrayList<>();

        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(uploadDir, fileName);
                Files.write(filePath, file.getBytes());
                filePaths.add("images/hostels/" + fileName); // relative path
            }
        }


        return filePaths;
    }
    public static List<String> replaceFiles(String uploadDir, MultipartFile[] newFile,List<String> oldPaths) throws IOException{
        if(!(oldPaths==null)){
            for(String path:oldPaths){
                File oldFile=new File(path);
                if(oldFile.exists()){
                    oldFile.delete();
                }
            }
        }
        return saveFiles(uploadDir,newFile);
    }

}
