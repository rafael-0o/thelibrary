package com.test.rafael.thelibrary.Service;

import com.test.rafael.thelibrary.Entity.User;
import com.test.rafael.thelibrary.Exception.UserAlreadyExistsException;
import com.test.rafael.thelibrary.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public User save(User user){
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("Email já cadastrado");
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new UserAlreadyExistsException("Username já cadastrado");
        }
        String password = user.getPassword();
        user.setPassword(passwordEncoder.encode(password));
        return userRepository.save(user);
    }
}
