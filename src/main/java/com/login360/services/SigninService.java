package com.login360.services;

import java.util.Map;

import org.apache.tomcat.websocket.AuthenticationException;

import com.login360.dto.SigninDto;


public interface SigninService {

	Map<String,Object> signinUser(SigninDto signinDto) throws AuthenticationException;

}
