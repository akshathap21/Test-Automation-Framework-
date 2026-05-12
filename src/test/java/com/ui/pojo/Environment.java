package com.ui.pojo;

public class Environment {
	private String URL;
	private int MAX_NO_OF_ATTEMPTS;

	public int getMAX_NO_OF_ATTEMPTS() {
		return MAX_NO_OF_ATTEMPTS;
	}

	public void setMAX_NO_OF_ATTEMPTS(int mAX_NO_OF_ATTEMPTS) {
		MAX_NO_OF_ATTEMPTS = mAX_NO_OF_ATTEMPTS;
	}

	public String getUrl() {
		return URL;
	}

	public void setUrl(String URL) {
		this.URL = URL;
	}
	
}
