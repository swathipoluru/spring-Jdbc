package com.coders.springjdbc.dao;

import com.coders.springjdbc.first.Student;

public interface Dao {

	void insertData(Student std);

	void updateData(Student std);

	void deleteData(Student std);

	void selectStudentById(Student std);

	void selectStudentDetails();
	
	

}
