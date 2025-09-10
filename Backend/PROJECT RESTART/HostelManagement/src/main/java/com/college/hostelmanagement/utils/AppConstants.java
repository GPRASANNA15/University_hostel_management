package com.college.hostelmanagement.utils;

public class AppConstants
{
    public static enum UserStatus {
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum WardenStatus{
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum StudentStatus{
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum ParentStatus{
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum RoomStatus{
        PENDING,AVAILABLE,FULL,TERMINATED
    }
    public static enum HostelStatus{
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum GatepassStatus{
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum ComplaintStatus{
        PENDING,APPROVED,REJECTED,TERMINATED
    }
    public static enum AdmissionStatus{
        PENDING,APPROVED,REJECTED,TERMINATED,CANCELLED
    }
    public static enum StudentDetailStatus{
        PENDING,APPROVED,REJECTED,TERMINATED;
    }

    public static enum Days{
        MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY
    }
    public static enum Id{
        SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY
    }

    public static enum Role{
        Student,Admin,Warden,Parent
    }
    public static enum GatepassType{
        LOCAL,LONGDAY
    }
    public static enum ParentApproval{
        PENDING,APPROVED,REJECTED
    }
    public static enum FeeManagementStatus{
        PENDING,ACTIVE,TERMINATED
    }
    public static enum PaymentStatus{
        PENDING,SUCCESSFUL,FAILED
    }
    public static enum FeeManagementRuleStatus{
        PENDING,ACTIVE,INACTIVE
    }
}
