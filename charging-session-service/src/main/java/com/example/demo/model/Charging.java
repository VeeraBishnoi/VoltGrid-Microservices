package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Charging {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private Long bookingId;
private Long vehicleId;
private Long stationId;
private Double unitsConsumed;
private Integer durationMinutes;
private String  sessionStatus;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public Long getBookingId() {
	return bookingId;
}
public void setBookingId(Long bookingId) {
	this.bookingId = bookingId;
}
public Long getVehicleId() {
	return vehicleId;
}
public void setVehicleId(Long vehicleId) {
	this.vehicleId = vehicleId;
}
public Long getStationId() {
	return stationId;
}
public void setStationId(Long stationId) {
	this.stationId = stationId;
}
public Double getUnitsConsumed() {
	return unitsConsumed;
}
public void setUnitsConsumed(Double unitsConsumed) {
	this.unitsConsumed = unitsConsumed;
}
public Integer getDurationMinutes() {
	return durationMinutes;
}
public void setDurationMinutes(Integer durationMinutes) {
	this.durationMinutes = durationMinutes;
}
public String getSessionStatus() {
	return sessionStatus;
}
public void setSessionStatus(String sessionStatus) {
	this.sessionStatus = sessionStatus;
}
}
