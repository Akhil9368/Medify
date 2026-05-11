package Avyaktbackend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;


@Entity
@Table(name = "inquiries")
public class Inquires {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id; 
	 @Column(name = "full_name", nullable = false)
	 private String fullname;
	 @Column(name= "email" ,nullable = false, unique = true)
	 @Email(message = "Invalid email format")
	 private String email;
	 @Column(name= "organisation")
	 private String orgainsation;
	 @Column(name= "inquiry_type",nullable = false)
	 private String inquiry_type;
	 @Column(columnDefinition = "TEXT")
	 private String message;
	 @Column(name = "review", nullable = false)
	 private Boolean isReview = false;
	 
	 
	 private LocalDateTime createdAt;
	 
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getFullname() {
		 return fullname;
	 }
	 public void setFullname(String fullname) {
		 this.fullname = fullname;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public String getOrgainsation() {
		 return orgainsation;
	 }
	 public void setOrgainsation(String orgainsation) {
		 this.orgainsation = orgainsation;
	 }
	 public String getInqueires() {
		 return inquiry_type;
	 }
	 public void setInqueires(String inquiry_type) {
		 this.inquiry_type = inquiry_type;
	 }
	 public String getMessage() {
		 return message;
	 }
	 public void setMessage(String message) {
		 this.message = message;
	 }
	 public LocalDateTime getCreatedAt() {
		 return createdAt;
	 }
	 public void setCreatedAt(LocalDateTime createdAt) {
		 this.createdAt = createdAt;
	 }
	 public String getInquiry_type() {
		 return inquiry_type;
	 }
	 public void setInquiry_type(String inquiry_type) {
		 this.inquiry_type = inquiry_type;
	 }
	 public Boolean getIsReview() {
		 return isReview;
	 }
	 public void setIsReview(Boolean isReview) {
		 this.isReview = isReview;
	 }
	 
	 
	 
	 	  

}
