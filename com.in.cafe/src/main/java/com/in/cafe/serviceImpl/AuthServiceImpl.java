package com.in.cafe.serviceImpl;

import com.in.cafe.dao.UserRepository;
import com.in.cafe.dto.request.UserRequest;
import com.in.cafe.dto.response.MessageResponse;
import com.in.cafe.entity.User;
import com.in.cafe.enums.Role;
import com.in.cafe.exception.EmailAlreadyExistsException;
import com.in.cafe.security.JwtUtil;
import com.in.cafe.service.AuthService;
import com.in.cafe.service.EmailService;
import com.in.cafe.util.ServiceUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;


@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private ServiceUtils serviceUtils;

   @Override
    public MessageResponse signup(UserRequest userRequest) {
     log.info(" We are inside signup a {}", userRequest);
        if(userRepository.existsByEmail(userRequest.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists");

        }

      User user = new User();
        user.setEmail(userRequest.getEmail());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setFullName(userRequest.getFullName());
        user.setRole(Role.USER);
        user.setActive(true);
        user.setEmailVerified(false);
        String verificationToken = UUID.randomUUID().toString();
        user.setVerificationToken(verificationToken);
        user.setVerificationTokenExpiry(Instant.now().plusSeconds(86400));
        userRepository.save(user);
        emailService.sendVerificationEmail(userRequest.getEmail(), verificationToken);

        return   new MessageResponse("Registration is successful ,please check your email account");


    }
}
