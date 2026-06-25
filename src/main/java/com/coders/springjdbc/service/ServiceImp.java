package com.coders.springjdbc.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.coders.springjdbc.dao.Dao;
import com.coders.springjdbc.first.Student;
@Component
public class ServiceImp implements Service {
	Scanner sc=new Scanner(System.in);
	@Autowired
	Student std;
	@Autowired
	Dao dao;
	

	@Override
	public void insertDataIntoStudent() {
		
		// taking input
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter student details for insert");
		System.out.println("enter id :");
		int id=sc.nextInt();
		System.out.println("enter name :");
		String name=sc.next();
		System.out.println("enter age :");
		int age=sc.nextInt();
		System.out.println("enetr marks :");
		int marks=sc.nextInt();
		
		
		//setting values to std object
		
		std.setId(id);
		std.setName(name);
		std.setAge(age);
		std.setMarks(marks);
		
		dao.insertData(std);
	
		
	}

	@Override
	public void updateStudnetDetails() {
		
		System.out.println("enter student details for Update");
		System.out.println("enter id :");
		int id=sc.nextInt();
		System.out.println("enter name :");
		String name=sc.next();
		
		
		std.setId(id);
		std.setName(name);
		dao.updateData(std);
		
	}

	@Override
	public void deleteStudentDetails() {
		System.out.println("enter student details for Delete");
		System.out.println("enter id :");
		int id=sc.nextInt();
		std.setId(id);
		
		dao.deleteData(std);
		
		
	}

	@Override
	public void selectStudentById() {
		System.out.println("enter student Details");
		System.out.println("enter id :");
		int id=sc.nextInt();
		std.setId(id);
		
		dao.selectStudentById(std);
		
		
		
	}

	@Override
	public void selectStudentDetails() {
		dao.selectStudentDetails();
		
		
	}
	
	

}
