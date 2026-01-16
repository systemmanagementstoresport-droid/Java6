package com.poly.dao;

import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.poly.entity.StudentMap;
import com.poly.entity.student;

@Repository
public class StudentDao {
	RestTemplate rest = new RestTemplate();
	String url = "https://baove1-837b1-default-rtdb.firebaseio.com/students.json";

	private String getUrl(String key) {
		return url.replace(".json", "/"+key+".json");
	}
	
	public StudentMap findAll() {
		return rest.getForObject(url, StudentMap.class);
	}
	
	public student findByKey(String key) {
		return rest.getForObject(getUrl(key), student.class);
	}
	
	public String create(student data) {
		HttpEntity<student> entity = new HttpEntity<>(data);
		JsonNode res = rest.postForObject(url, entity, JsonNode.class);
		return res.get("name").asText();
	}
	
	public student update(String key, student data) {
		HttpEntity<student> entity = new HttpEntity<>(data);
		rest.put(getUrl(key),entity);
		return data;
	}
	
	public void delete(String key) {
		rest.delete(getUrl(key));
	}				
	
}
