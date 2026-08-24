package com.HospitalManagement.Register;

import com.HospitalManagement.Form.RegisterForm;
import com.HospitalManagement.GlobalException.RegisterFormFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
@RestController
@RequestMapping("/reg/appointment")
public class RegisterController {
    private final List<RegisterForm> registerlist = new ArrayList<>();
    private final AtomicLong regcount = new AtomicLong();

    @PostMapping
    public ResponseEntity<RegisterForm> bookappointment(@Valid @RequestBody
                                                        RegisterForm registerform){
        registerform.setAppointmentid(regcount.incrementAndGet());
        registerlist.add(registerform);

        return new ResponseEntity<>(registerform, HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<RegisterForm>>Getallrecord(){
        return ResponseEntity.ok(registerlist);
    }

    @GetMapping("{/id}")
    public ResponseEntity<RegisterForm> registerid(@PathVariable Long id){
        RegisterForm registerForm =  registerlist.stream().
                filter(r-> r.getAppointdate().equals(id)).findFirst().
                orElseThrow(()-> new RegisterFormFoundException(id));
        return ResponseEntity.ok(registerForm);

    }
    //update
    @PutMapping("/{id}")
    public ResponseEntity<RegisterForm> updateregister(@PathVariable Long id, @Valid
    @RequestBody RegisterForm updateregister){
        RegisterForm registerForm = registerlist.stream().
                filter(r ->r.getAppointdate().equals(id)).findFirst().
                orElseThrow(()-> new RegisterFormFoundException(id));

        registerForm.setPatientname(updateregister.getPatientname());
        registerForm.setDoctorname(updateregister.getDoctorname());
        registerForm.setDisease(updateregister.getDisease());
        registerForm.setAppointdate(updateregister.getAppointdate());

        return ResponseEntity.ok(registerForm);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>Cancelreg(@PathVariable Long id){
        boolean removed = registerlist.removeIf(r ->
                r.getAppointmentid().equals(id));

        if(!removed){
            throw new RegisterFormFoundException(id);
        }
        return ResponseEntity.noContent().build();
    }



}

