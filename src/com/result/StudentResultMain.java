package com.result;

import java.util.Scanner;

public class StudentResultMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Name:");
		String StudentName=sc.nextLine();
		System.out.println("Enter Student Id:");
		int StudentId=sc.nextInt();
		System.out.println("Enter Course Name:");
		String CourseName=sc.next();
		System.out.println("Enter Subject Marks:");
		double SubjectMarks=sc.nextDouble();
		StudentResult obj=new StudentResult(StudentName,StudentId,CourseName,SubjectMarks);
		boolean result=true;
		while(result) {
			System.out.println("1. Add more subject marks");
			System.out.println("2. calculate grade");
			System.out.println("3. view total marks");
			System.out.println("4. Exit");
			System.out.println("Select option 1-4:");
			int option=sc.nextInt();
			switch(option) {
			case 1:{
				System.out.println("Enter more subject Marks:");
				 SubjectMarks=sc.nextInt();
				 sc.nextLine();
				 obj.addMarks(SubjectMarks);
				 break;
			}
			case 2:{
				System.out.println("Grade:");
				obj.calculateGrade();
				break;
			}
			case 3:{
				System.out.println("Total Marks:");
				obj.TotalMarks();
				break;
			}
			case 4:{
				System.out.println("Thank you! Result processing completed");
				result=false;
				break;
			}
			default:{
				System.out.println("Invalid Option");
			}
			}
		}
sc.close();
	}

} 
