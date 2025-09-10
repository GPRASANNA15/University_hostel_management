package com.college.hostelmanagement.updateDTO;

import com.college.hostelmanagement.utils.AppConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

public class GatepassUpdateDTO {
    private AppConstants.GatepassType gatepassType;

    private String exitTime;

    private String entryTime;
    private AppConstants.ParentApproval guardianApproval;

    private AppConstants.GatepassStatus status;

    public String getExitTime() {
        return exitTime;
    }

    public void setExitTime(String exitTime) {
        this.exitTime = exitTime;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime;
    }
    public AppConstants.GatepassStatus getStatus() {
        return status;
    }

    public void setStatus(AppConstants.GatepassStatus status) {
        this.status = status;
    }

    public AppConstants.ParentApproval getGuardianApproval() {
        return guardianApproval;
    }

    public void setGuardianApproval(AppConstants.ParentApproval guardianApproval) {
        this.guardianApproval = guardianApproval;
    }

    public AppConstants.GatepassType getGatepassType() {
        return gatepassType;
    }

    public void setGatepassType(AppConstants.GatepassType gatepassType) {
        this.gatepassType = gatepassType;
    }

    @AssertTrue(message = "At least one field is required for update.")
    @JsonIgnore
    public boolean isValid() {
        return  (exitTime!=null&&!exitTime.isEmpty())||
                (entryTime!=null&&entryTime.isEmpty())||
                (guardianApproval!=null)||
                (gatepassType!=null)||
                (status != null);
    }

}
