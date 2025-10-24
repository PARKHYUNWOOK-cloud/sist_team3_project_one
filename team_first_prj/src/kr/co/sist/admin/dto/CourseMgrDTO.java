package kr.co.sist.admin.dto;

import java.util.Date;

public class CourseMgrDTO {
	private int courseCode,profNum;
	private String courseName,profName;
	private Date courseStartDate,courseEndDate,courseInputDate;

	
	
	
	public CourseMgrDTO() {
		super();
	}
	public CourseMgrDTO(int courseCode, int profNum, String courseName, String profName, Date courseStartDate,
			Date courseEndDate, Date courseInputDate) {
		super();
		this.courseCode = courseCode;
		this.profNum = profNum;
		this.courseName = courseName;
		this.profName = profName;
		this.courseStartDate = courseStartDate;
		this.courseEndDate = courseEndDate;
		this.courseInputDate = courseInputDate;
	}
	public int getCourseCode() {
		return courseCode;
	}
	public void setCourseCode(int courseCode) {
		this.courseCode = courseCode;
	}
	public int getProfNum() {
		return profNum;
	}
	public void setProfNum(int profNum) {
		this.profNum = profNum;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getProfName() {
		return profName;
	}
	public void setProfName(String profName) {
		this.profName = profName;
	}
	public Date getCourseStartDate() {
		return courseStartDate;
	}
	public void setCourseStartDate(Date courseStartDate) {
		this.courseStartDate = courseStartDate;
	}
	public Date getCourseEndDate() {
		return courseEndDate;
	}
	public void setCourseEndDate(Date courseEndDate) {
		this.courseEndDate = courseEndDate;
	}
	public Date getCourseInputDate() {
		return courseInputDate;
	}
	public void setCourseInputDate(Date courseInputDate) {
		this.courseInputDate = courseInputDate;
	}
	
	
	
	
	
}//class
