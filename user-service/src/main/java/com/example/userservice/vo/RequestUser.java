package com.example.userservice.vo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestUser {

    @NotNull(message = "이메일은 null 이 될 수 없습니다.")
    @Size(min = 2, message = "이메일은 최소 두자리 이상이어야 합니다.")
    @Email
    private String email;

    @NotNull(message = "이름은 null 이 될 수 없습니다.")
    @Size(min = 2, message = "이름은 최소 두자리 이상이어야 합니다.")
    private String name;

    @NotNull(message = "이름은 null 이 될 수 없습니다.")
    @Size(min = 8, message = "비밀번호는 최소 여덟자리 이상이어야 합니다.")
    private String pwd;
}
