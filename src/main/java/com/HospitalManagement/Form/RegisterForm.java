package com.HospitalManagement.Form;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class RegisterForm {
    private Long appointmentid;

    @NotBlank(message = "Patient are required")
    private String patientname;

    @NotBlank(message = "Doctor Name is required")
    private String doctorname;

    @NotBlank(message = "Disease field are cannot be empty")
    private String disease;

    @NotBlank(message = "Appointment dete is required")
    private LocalDate appointdate;

    public Long getAppointmentid() {
        return appointmentid;
    }

    public void setAppointmentid(Long appointmentid) {
        this.appointmentid = appointmentid;
    }

    public String getPatientname() {
        return patientname;
    }

    public void setPatientname(String patientname) {
        this.patientname = patientname;
    }

    public String getDoctorname() {
        return doctorname;
    }

    public void setDoctorname(String doctorname) {
        this.doctorname = doctorname;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public LocalDate getAppointdate() {
        return appointdate;
    }

    public void setAppointdate(LocalDate appointdate) {
        this.appointdate = appointdate;
    }

    public RegisterForm(Long appointmentid, String patientname, String doctorname,
                        LocalDate appointdate, String disease) {
        this.appointmentid = appointmentid;
        this.patientname = patientname;
        this.doctorname = doctorname;
        this.appointdate = appointdate;
        this.disease = disease;


    }
}
