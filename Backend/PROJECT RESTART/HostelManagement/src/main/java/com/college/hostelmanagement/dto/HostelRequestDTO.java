package com.college.hostelmanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
public class HostelRequestDTO {

    @NotBlank
    private String name;
   @Positive(message="give a valid capacity")
    private int capacity;
    @NotNull
    private  MultipartFile[] pictures;
    @NotBlank
    private String hostelTimings;




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public MultipartFile[] getPictures() {
        return pictures;
    }

    public void setPictures(MultipartFile[] pictures) {
        this.pictures = pictures;
    }

    public String getHostelTimings() {
        return hostelTimings;
    }

    public void setHostelTimings(String hostelTimings) {
        this.hostelTimings = hostelTimings;
    }



    }
