package com.kaushik.hackerearth.api.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kaushik.hackerearth.api.domain.DisplayTabInfo;
import com.kaushik.hackerearth.api.service.DisplayService;
import com.kaushik.hackerearth.api.service.UserService;
import com.kaushik.hackerearth.api.util.Constants;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @author vikash
 *
 */
@Api(tags = "DisplayTab")
@RestController
@RequestMapping(Constants.V1_BASE_URL+"/display")
public class DisplayController {

	
	@Autowired
	private DisplayService displayService;
	
	@Autowired
	private UserService userService;
	
	@ApiOperation(value = "API to fetch display tab of logged in user")
	@GetMapping(value = "/tabs", produces = {"application/json"} )
	public ResponseEntity<List<DisplayTabInfo>> getDisplayTab(HttpServletRequest request) {
		String userId = userService.getLoggedInUserId(request);
		List<DisplayTabInfo> displayTabInfo =  displayService.getDisplayTabDetails(userId);
		return new ResponseEntity<>(displayTabInfo, HttpStatus.OK);
		
		
	}
	
}
