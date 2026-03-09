package com.student.crud.entity;

import jakarta.persistence.*;

@Entity
@Table(name="students")


public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name="id")
    private Long id;
    
    @Column(name="name")
    private String name;
    
    @Column(name="StudentGroup")
    private String StudentGroup;
    
    @Column(name="course")
    private String course;
    
    @Column(name="age")
    private Integer age;
    
    public Student() {
    }
    
    
    public Student(Long id,String name, String StudentGroup, String course, Integer age) {
        this.id=id;
    	this.name=name;
        this.StudentGroup=StudentGroup;
        this.course=course;
        this.age=age;
    }
    
    
    
    public Long getId() {
    	return id;
    }
    
    public void setId(Long id) {
    	this.id=id;
    }
    
    public String getName() {
    	return name;
    }
    public void setName(String name) {
    	this.name=name;
    }
    
    public String getStudentGroup() {
    	return StudentGroup;
    }
    public void setstudentGroup(String StudentGroup) {
    	this.StudentGroup=StudentGroup;
    }
    
    public String getCourse() {
    	return course;
    }
    public void setCourse(String course) {
    	this.course=course;
    }
    
    
    public Integer getAge() {
    	return age;
    }
    public void setAge(Integer age) {
    	this.age=age;
    }
    
    
}
