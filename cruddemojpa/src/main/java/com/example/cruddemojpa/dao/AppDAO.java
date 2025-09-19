package com.example.cruddemojpa.dao;

import com.example.cruddemojpa.entity.Instructor;

public interface AppDAO {

	void save(Instructor theInstructor);
	
	Instructor findInstructorById(int theId);
	
	void deleteInstructorById(int theId);
}
