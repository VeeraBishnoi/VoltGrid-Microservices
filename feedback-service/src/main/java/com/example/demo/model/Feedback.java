package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Feedback {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private Long userId;
private Long stationId;
private Long sessionId;
private Integer rating;
private String comments;
private LocalDate feedbackDate;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public Long getUserId() {
	return userId;
}
public void setUserId(Long userId) {
	this.userId = userId;
}
public Long getStationId() {
	return stationId;
}
public void setStationId(Long stationId) {
	this.stationId = stationId;
}
public Long getSessionId() {
	return sessionId;
}
public void setSessionId(Long sessionId) {
	this.sessionId = sessionId;
}
public Integer getRating() {
	return rating;
}
public void setRating(Integer rating) {
	this.rating = rating;
}
public String getComments() {
	return comments;
}
public void setComments(String comments) {
	this.comments = comments;
}
public LocalDate getFeedbackDate() {
	return feedbackDate;
}
public void setFeedbackDate(LocalDate feedbackDate) {
	this.feedbackDate = feedbackDate;
}
}
