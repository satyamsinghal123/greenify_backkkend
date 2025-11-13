package com.backend.backkend.entity;

import org.springframework.data.annotation.Id;

public class PostEntity {
	
	@Id
	private String id;
	
	private String imageUrl;
	private String text;
	private String userId;
	private Integer likecount;
	public PostEntity(String imageUrl, String text, String userId) {
		super();
		this.imageUrl = imageUrl;
		this.text = text;
		this.userId = userId;
		this.likecount = 0;
		
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public Integer getLikecount() {
		return likecount;
	}
	public void setLikecount(Integer likecount) {
		this.likecount = likecount;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	
	
	
}
