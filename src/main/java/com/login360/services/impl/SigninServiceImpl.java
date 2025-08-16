package com.login360.services.impl;

import java.util.HashMap;
import java.util.Map;

import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.AppUsersRepositoryImpl;
import com.login360.dto.SigninDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.AppUsers;
import com.login360.services.AppUserServices;
import com.login360.services.SigninService;
import com.login360.util.ExceptionMessageUtil;
import com.login360.util.JwtServiceUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SigninServiceImpl implements SigninService {
    public static final String ACCESS_TOKEN = "accessToken";
    public static final String USER = "user";

    private final AppUsersRepositoryImpl appUsersRepositoryImpl;
    private final JwtServiceUtil jwtServiceUtil;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AppUserServices appUserServices;

    public SigninServiceImpl(AppUsersRepositoryImpl appUsersRepositoryImpl,
                            JwtServiceUtil jwtServiceUtil,
                            BCryptPasswordEncoder passwordEncoder,
                            AppUserServices appUserServices) {
        this.appUsersRepositoryImpl = appUsersRepositoryImpl;
        this.jwtServiceUtil = jwtServiceUtil;
        this.passwordEncoder = passwordEncoder;
        this.appUserServices = appUserServices;
    }

    @Override
    public Map<String, Object> signinUser(SigninDto signinDto) throws AuthenticationException {
        log.info("Signin attempt for email: {}", signinDto.getEmail());
        try {
            final AppUsers appUser = appUsersRepositoryImpl.findByemail(signinDto.getEmail())
                    .orElseThrow(() -> new CustomRuntimeException(ExceptionMessageUtil.USER_NOT_FOUND));
            validateUserStatus(appUser);
            validatePassword(signinDto.getPassword(), appUser);
            return generateUserInfo(appUser);

        } catch (CustomRuntimeException e) {
            log.error("Error processing signin for email: {} - {}", signinDto.getEmail(), e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error during signin for email: {} - {}", signinDto.getEmail(), e.getMessage());
            throw new CustomRuntimeException(ExceptionMessageUtil.INVALID_USER);
        }
    }

    private void validateUserStatus(AppUsers appUser) {
        if (!appUser.isActive()) {
            throw new CustomRuntimeException(ExceptionMessageUtil.USER_DEACTIVATED);
        }
    }
    
    private void validatePassword(String inputPassword, AppUsers appUser) throws AuthenticationException {
        if (!passwordEncoder.matches(inputPassword, appUser.getPassword())) {
            throw new AuthenticationException(ExceptionMessageUtil.INVALID_USERNAME_PASSWORD);
        }
    }

    private Map<String, Object> generateUserInfo(AppUsers appUser) {
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put(USER, appUserServices.frameUser(appUser, "MUL"));
        userInfo.put(ACCESS_TOKEN, jwtServiceUtil.generateToken(appUser, appUser));
        return userInfo;
    }
}
