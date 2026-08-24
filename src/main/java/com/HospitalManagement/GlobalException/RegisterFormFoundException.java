package com.HospitalManagement.GlobalException;

public class RegisterFormFoundException extends RuntimeException{
    public RegisterFormFoundException(Long id) {
        super("Register not fond in id :" + id);
    }
}
