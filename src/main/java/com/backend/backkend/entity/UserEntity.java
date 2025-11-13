package com.backend.backkend.entity;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;

public class UserEntity {


	@Id
	private String id;
	
	private String email;

	private String name;
	private String password;
	private List<String> postIds = new ArrayList<>();
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public List<String> getPostIds() { return postIds; }
    public void setPostIds(List<String> postIds) { this.postIds = postIds; }
	public UserEntity() {
	}
	
	
}
