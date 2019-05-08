package com.kaushik.hackerearth.api.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.kaushik.hackerearth.api.domain.DisplayTabInfo;

/**
 * @author vikash
 *
 */
@Service
public class DisplayService {
	
	private static final ModelMapper modelMapper = new ModelMapper();

	public List<DisplayTabInfo> getDisplayTabDetails(String userId) {
		// TODO Auto-generated method stub
		return null;
	}

}
