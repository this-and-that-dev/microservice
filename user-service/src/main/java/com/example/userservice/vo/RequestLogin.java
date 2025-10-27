package com.example.userservice.vo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestLogin {

    @NotNull(message = "이메일 값이 비어있으면 안돼요.")
    @Size(min = 2, message = "최소 두글자 이상 입력해주세요.")
    @Email
    private String email;

    @NotNull(message = "패스워드 값이 비어있으면 안돼요.")
    @Size(min = 8, message = "최소 여덟글자 이상 입력해주세요.")
    private String password;
}
