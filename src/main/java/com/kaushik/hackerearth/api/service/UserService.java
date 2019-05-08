package com.kaushik.hackerearth.api.service;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.kaushik.hackerearth.api.dataaccess.UserRepository;
import com.kaushik.hackerearth.api.domain.ApplicationResponse;
import com.kaushik.hackerearth.api.domain.UserInfo;
import com.kaushik.hackerearth.api.util.Constants;



@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;

	public ApplicationResponse saveUserDetails(UserInfo userInfo) {
		// TODO Auto-generated method stub
		return null;
	}
	public String getLoggedInUserId(HttpServletRequest request) {
		String mimic = getHeaderValueByName(request, Constants.HEADER_MIMIC);
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = (String) auth.getPrincipal();
		String username = userRepository.findByEmail(email).getName();
		return !StringUtils.isEmpty(mimic)? mimic : username;
	}

	private String getHeaderValueByName(HttpServletRequest request, String key) {
		String userName = null;
		if (key == Constants.HEADER_MIMIC) {
			if (request.getHeader(key) != null) {
				userName = request.getHeader(key);
			} else {
				userName = null;
			}
		} else if (key == Constants.HEADER_TOKEN) {

			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			String email = (String) auth.getPrincipal();

			userName = userRepository.findByEmail(email).getName();
		}
		return userName;
	}
	
}
