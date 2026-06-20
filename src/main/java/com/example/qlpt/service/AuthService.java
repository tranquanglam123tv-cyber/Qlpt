package com.example.qlpt.service;

import com.example.qlpt.config.JwtTokenProvider;
import com.example.qlpt.dto.auth.AuthResponse;
import com.example.qlpt.dto.auth.LoginRequest;
import com.example.qlpt.dto.auth.RegisterRequest;
import com.example.qlpt.dto.auth.UserResponse;
import com.example.qlpt.entity.user.User;
import com.example.qlpt.reponsitory.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }
    //ĐĂNG KÍ
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        User savedUser = userRepository.save(user);
        return new UserResponse(savedUser.getId(),savedUser.getEmail(), savedUser.getFullName(), savedUser.getPhoneNumber());
    }

    //ĐĂNG NHẬP
    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail((request.getEmail()));
        if(user == null){
            throw new RuntimeException("Email or password is not correct");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email or Password is not correct");
        }
        String token = jwtTokenProvider.generateToken(user.getEmail());
        return new AuthResponse(token, "bearer");
    }
}
