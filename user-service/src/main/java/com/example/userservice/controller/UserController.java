package com.example.userservice.controller;

import com.example.userservice.dto.UserDto;
import com.example.userservice.jpa.UserEntity;
import com.example.userservice.service.UserService;
import com.example.userservice.vo.RequestUser;
import com.example.userservice.vo.ResponseUser;
import io.micrometer.core.annotation.Timed;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/") //그냥 명시적으로 해봄 안해도됨
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    private final Environment env;

    @Value("${greeting.message:}")
    private String greetingMessage;

    @GetMapping("/health_check")
    @Timed(value = "users.status", longTask = true)
    public String status() {
        return String.format("UserService \n local.server.port = %s \n"
                        + "server.port = %s \n"
                        + "token secret = %s \n"
                        + "token expiration-time = %s"
                , env.getProperty("local.server.port")
                , env.getProperty("server.port")
                , env.getProperty("token.secret")
                , env.getProperty("token.expiration-time"));
    }

    @GetMapping("/welcome")
    // longTask 를 true 로 설정하면 해당 메소드가
    // 비동기적으로 실행되는 메소드일때 곧 바로 반환할수가 있는데 모든 작업이 끝날때까지의 실행시간을 구한다.
    @Timed(value = "users.welcome", longTask = true)
    public String welcome() {
        return greetingMessage;
    }

    @PostMapping("/users")
    public ResponseEntity<ResponseUser> createUsers(@RequestBody RequestUser requestUser) {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        UserDto map = modelMapper.map(requestUser, UserDto.class);
        userService.createUser(map);

        ResponseUser responseUser = modelMapper.map(map, ResponseUser.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseUser);
    }

    @GetMapping("/users")
    public ResponseEntity<List<ResponseUser>> getUsers() {
        Iterable<UserEntity> allUsers = userService.getAllUsers();
        List<ResponseUser> responseUsers = new ArrayList<>();
        allUsers.forEach(v -> {
            responseUsers.add(new ModelMapper().map(v, ResponseUser.class));
        });

        return ResponseEntity.ok(responseUsers);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<ResponseUser> getUsers(@PathVariable String userId) {
        UserDto userDto = userService.getUserById(userId);
        ResponseUser responseUser = new ModelMapper().map(userDto, ResponseUser.class);
        return ResponseEntity.ok(responseUser);
    }
}
