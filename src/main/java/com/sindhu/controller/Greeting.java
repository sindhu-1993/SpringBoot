package com.sindhu.controller;

import org.springframework.stereotype.Component;

@Component
public class Greeting {
	
	
	private long id;
	private String Content;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getContent() {
		return Content;
	}
	public void setContent(String content) {
		Content = content;
	}

}
