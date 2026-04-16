package com.result;

public class StudentResult {
String studentName;
int studentId;
String courseName;
double totalMarks;
public StudentResult(String studentName,int studentId,String courseName,double totalMarks) {
	this.studentName=studentName;
	this.studentId=studentId;
	this.courseName=courseName;
	this.totalMarks=totalMarks;
	System.out.println("Student Record Created Successfully");
}
public void addMarks(double marks) {
	if(marks<=0) {
		System.out.println("Invalid marks entered");
	}else {
		totalMarks += marks;
		System.out.println("Update Successful!"+totalMarks);
	}
}
public void calculateGrade() {
	if(totalMarks>=90) {
		System.out.println(totalMarks+"Grade A");
	}else if(totalMarks>=80 && totalMarks<=89) {
		System.out.println(totalMarks+"Grade B");
	}else if(totalMarks>=70 && totalMarks<=79) {
		System.out.println(totalMarks+"Grade C");
	}else if(totalMarks>=60 && totalMarks<=69) {
		System.out.println(totalMarks+"Grade D");
	}else if(totalMarks<60){
		System.out.println(totalMarks+"Fail");
	}else {
		System.out.println("No Marks available to calculate");
	}
}
public void TotalMarks() {
	System.out.println(totalMarks);
}
}
