package com.spring.Springannotations;

public class Patient {
 private int patientId;
 private String patientName;
 private String contact;
public int getPatientId() {
	return patientId;
}
public void setPatientId(int patientId) {
	this.patientId = patientId;
}
public String getPatientName() {
	return patientName;
}
public void setPatientName(String patientName) {
	this.patientName = patientName;
}
public String getContact() {
	return contact;
}
public void setContact(String contact) {
	this.contact = contact;
}

public String toDisplayData() {
	return "Patient [patientId=" + patientId + ", patientName=" + patientName + ", contact=" + contact + "]";
}
 
}
