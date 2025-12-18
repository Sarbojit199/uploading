package com.in.cafe.service;

import com.in.cafe.dto.request.UserRequest;
import com.in.cafe.dto.response.MessageResponse;
import jakarta.validation.Valid;

public interface AuthService {

    MessageResponse signup(UserRequest userRequest);
}
