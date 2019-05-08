package com.kaushik.hackerearth.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kaushik.hackerearth.api.domain.ApplicationResponse;
import com.kaushik.hackerearth.api.domain.Result;
import com.kaushik.hackerearth.api.domain.UserInfo;
import com.kaushik.hackerearth.api.service.UserService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * @author vikash
 *
 */
@Api(tags = "user")
@RequestMapping("/user")
@RestController
public class UserController {
	
	@Autowired
	private UserService userService;

	@ApiOperation("API to save user details")
	@PostMapping(value = "" , produces = {"application/json"}, consumes = {"application/json"})
	public ResponseEntity<Result> userSignUp(
			@RequestBody @ApiParam(value = "JSON data", required = true) UserInfo userInfo){
		ApplicationResponse response = userService.saveUserDetails(userInfo);
	return new ResponseEntity<>(response.getResult(), response.getStatus());
}
	/*

	ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
	
	*/
}
