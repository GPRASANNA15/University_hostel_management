package com.college.hostelmanagement.updateDTO;



import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class HostelUpdateDTO {
    //@Positive(message="room number cannot be negative")
    private Integer capacity;
    private MultipartFile[] pictures;
    private String name;
    private AppConstants.HostelStatus status;
   // @Pattern(regexp = "^(0[1-9]|1[0-2]):[0-5][0-9] [APap][Mm] - (0[1-9]|1[0-2]):[0-5][0-9] [APap][Mm]$", message = "Hostel timings must be in 12-hour format (hh:mm AM/PM - hh:mm AM/PM)")
    private String hostelTimings;

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public MultipartFile[] getPictures() {
        return pictures;
    }

    public void setPictures(MultipartFile[] pictures) {
        this.pictures = pictures;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AppConstants.HostelStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.HostelStatus status) {
        this.status = status;
    }

    public String getHostelTimings() {
        return hostelTimings;
    }

    public void setHostelTimings(String hostelTimings) {
        this.hostelTimings = hostelTimings;
    }
    @AssertTrue(message = "At least one field is required for update.")
    @JsonIgnore
    public boolean isValid() {
        return (pictures!= null) ||
                (hostelTimings!=null && !hostelTimings.isEmpty())||
                (status != null)||
                (capacity>0)||
                (name!=null);
    }
}
