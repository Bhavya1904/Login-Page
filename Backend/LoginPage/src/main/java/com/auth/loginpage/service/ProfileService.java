package com.auth.loginpage.service;

import com.auth.loginpage.io.ProfileRequest;
import com.auth.loginpage.io.ProfileResponse;

public interface ProfileService {

    ProfileResponse createProfile(ProfileRequest profileRequest);
}
