package com.auth.loginpage.controller;

import com.auth.loginpage.io.ProfileRequest;
import com.auth.loginpage.io.ProfileResponse;
import com.auth.loginpage.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1.0")
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ProfileResponse registerProfile(@Valid @RequestBody ProfileRequest request){
        ProfileResponse response = profileService.createProfile(request);
//        todo: send email to user
        return response;

    }

}
