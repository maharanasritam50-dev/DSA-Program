package com.nit.constructor;

import java.util.Scanner;

public class Student {

	 String name;
	 int rollNo;
	 int age;
	 String course;
	 int noOfStudent;
	 
	 Student(String name,int rollNo,int age,String course){
		this.name= name;
		this.rollNo = rollNo;
		this.age = age;
		this.course = course;
	 }
	 public void studentDetails() {
		 System.out.println("Student Name: "+name);
		 System.out.println("Student roll Number: "+rollNo);
		 System.out.println("Student age: "+age);
		 System.out.println("Course: "+course);
	 }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of Student: ");
		int noOfStudent = Integer.parseInt(sc.nextLine());
		while(noOfStudent>=0) {
		System.out.println("Enter the student name: ");
		String name = sc.nextLine();
		System.out.println("Enter the student roll number: ");
		int rollNo  = sc.nextInt();
		System.out.println("Enter the student age: ");
		int age = sc.nextInt();
		System.out.println("Enter the student choseing course: ");
		sc.nextLine();
		String course = sc.nextLine();
		Student std = new Student(name,rollNo,age,course);
		
		noOfStudent -- ;
		
		std.studentDetails();
		}

	}

}
