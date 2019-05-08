package com.kaushik.hackerearth.api.domain;

import org.springframework.http.HttpStatus;

public class ApplicationResponse {

	private Result result;
	private HttpStatus status;

	public ApplicationResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ApplicationResponse(Result result, HttpStatus status) {
		super();
		this.result = result;
		this.status = status;
	}

	public Result getResult() {
		return result;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

}
