package com.paysure.middlewarecheckout.api.auth.model;

import java.io.Serializable;

public class JwtRequest implements Serializable {

	private static final long serialVersionUID = 5926468583005150707L;
	
	private String appId;
	private String secreteKey;

	//need default constructor for JSON Parsing
	public JwtRequest()
	{
		
	}

	public JwtRequest(String username, String password) {
		this.setAppId(username);
		this.setSecreteKey(password);
	}

	public String getAppId() {
		return this.appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getSecreteKey() {
		return this.secreteKey;
	}

	public void setSecreteKey(String secreteKey) {
		this.secreteKey = secreteKey;
	}

	@Override
	public String toString() {
		return "JwtRequest{" +
				"appId='" + appId + '\'' +
				", secreteKey='" + secreteKey + '\'' +
				'}';
	}
}