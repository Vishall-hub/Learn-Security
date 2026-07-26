package com.eventattendance.entity;

import com.eventattendance.entity.Enums.Post;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="faculty")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Faculty {

	@Id
    @Column(name = "faculty_id", length = 255)
    private String facultyId;
  

    private String name;

    @Column(unique = true)
    private String email;


    @Column(name="department", nullable = false, length = 50)
    private String department;


    @Enumerated(EnumType.STRING)
    private Post post;

	public String getFacultyId() {
		return facultyId;
	}

	public void setFacultyId(String facultyId) {
		this.facultyId = facultyId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
	}
    
   
}
