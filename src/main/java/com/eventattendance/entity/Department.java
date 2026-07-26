package com.eventattendance.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "department",
       uniqueConstraints = @UniqueConstraint(columnNames = {"dept_name", "section"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="dept_id")
    private int deptId;

    @Column(name="dept_name", nullable = false, length = 100)
    private String deptName;

    @Column(name="section", nullable = false)
    private char section;

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public char getSection() {
		return section;
	}

	public void setSection(char section) {
		this.section = section;
	}
    
    
}
