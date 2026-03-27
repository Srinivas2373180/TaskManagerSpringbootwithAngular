package com.cts.service;

import com.cts.dto.Response;
import com.cts.dto.UserRequest;
import com.cts.entity.User;


public interface UserService {

    Response<?> signUp(UserRequest userRequest);
    Response<?> login(UserRequest userRequest);
    User getCurrentLoggedInUser();

}
