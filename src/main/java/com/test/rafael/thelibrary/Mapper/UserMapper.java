package com.test.rafael.thelibrary.Mapper;

import com.test.rafael.thelibrary.Controller.Request.UserRequest;
import com.test.rafael.thelibrary.Entity.User;
import com.test.rafael.thelibrary.Controller.Response.UserResponse;

import lombok.experimental.UtilityClass;
@UtilityClass
public class UserMapper {
    public static User toUser (UserRequest userRequest){
        return User.builder()
        .name(userRequest.name())
        .email(userRequest.email())
        .password(userRequest.password())
        .build();
    }
    public static UserResponse toUserResponse (User user){
        return UserResponse.builder()
        .id(user.getId())
        .name(user.getName())
        .email(user.getEmail())
        .build();
    }
}
