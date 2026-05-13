package com.joblisting.model;

import java.util.Arrays;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="JobPost")
public class Post {
	@Id
	private String id;
	private String profile;
	private String desc;
	private String exp;
	private String tech[];
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public String getExp() {
		return exp;
	}
	public void setExp(String exp) {
		this.exp = exp;
	}
	public String[] getTech() {
		return tech;
	}
	public void setTech(String[] tech) {
		this.tech = tech;
	}
	public Post(String profile, String desc, String exp, String[] tech) {
		super();
		this.profile = profile;
		this.desc = desc;
		this.exp = exp;
		this.tech = tech;
	}
	
	public Post() {}
	@Override
	public String toString() {
		return "Post [profile=" + profile + ", desc=" + desc + ", exp=" + exp + ", tech=" + Arrays.toString(tech) + "]";
	}
	
}
