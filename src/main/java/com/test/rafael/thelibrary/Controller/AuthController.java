package com.test.rafael.thelibrary.Controller;

import org.springframework.security.authentication.BadCredentialsException;

import com.test.rafael.thelibrary.Exception.UsernameOrPasswordInvalidException;
import com.test.rafael.thelibrary.Mapper.UserMapper;
import com.test.rafael.thelibrary.Service.UserService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import com.test.rafael.thelibrary.Controller.Request.LoginRequest;
import com.test.rafael.thelibrary.Controller.Request.UserRequest;
import com.test.rafael.thelibrary.Controller.Response.LoginResponse;
import com.test.rafael.thelibrary.Controller.Response.UserResponse;
import com.test.rafael.thelibrary.Entity.User;
import com.test.rafael.thelibrary.config.TokenService;
import org.springframework.web.bind.annotation.PostMapping;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("thelibrary/auth")

public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UserService userService;
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest userRequest){
        User user = userService.save(UserMapper.toUser(userRequest));
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(UserMapper.toUserResponse(user));
    }
    @PostMapping("/login")
    public ResponseEntity <LoginResponse> login(@Valid @RequestBody LoginRequest request){
        try{
            UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(),request.password());
            Authentication authenticate = authenticationManager.authenticate(userAndPass);
            User user = (User) authenticate.getPrincipal();
            String token = tokenService.generateToken(user);
            return ResponseEntity.ok(new LoginResponse(token));
        }catch (BadCredentialsException e){
            throw new UsernameOrPasswordInvalidException("Username or password is invalid");
        }
    } 
}