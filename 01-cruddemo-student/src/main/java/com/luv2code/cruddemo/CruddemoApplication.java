package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.StudentDao;
import com.luv2code.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(StudentDao studentDao) {
        return  runner -> {
            //createStudent(studentDao);

            //createMultipleStudent(studentDao);

            //readStudent(studentDao);

            //queryAllStudents(studentDao);

            //queryForStudentsByLastName(studentDao);

            //updateStudent(studentDao);

            //deleteStudent(studentDao);

            deleteAllStudents(studentDao);
        };

    }

    private void deleteAllStudents(StudentDao studentDao) {
        System.out.println("Deleting all students...");
        int numDeleted = studentDao.deleteAll();
        if (numDeleted > 0) {
            System.out.println("Deleted all students successfully," +  numDeleted + " students were deleted.");
        }else {
            System.out.println("Failed to delete all students");
        }
    }

    private void deleteStudent(StudentDao studentDao) {
        int studentId = 4;
        System.out.println("Getting student with id: " + studentId);

        System.out.println("Deleting student with id: " + studentId);
        studentDao.delete(studentId);
        System.out.println("The student with id: " + studentId +  " has been deleted");
    }

    private void updateStudent(StudentDao studentDao) {
        int studentId = 1;
        System.out.println("Getting student with id: " + studentId);

        Student student = studentDao.findById(studentId);

        System.out.println("Updating student with id: " + studentId);

        student.setFirstName("Scooby");
        studentDao.update(student);

        System.out.println("Updated student : " + student);
    }

    private void queryForStudentsByLastName(StudentDao studentDao) {
        List<Student> students = studentDao.findByLastName("Mohamed");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void queryAllStudents(StudentDao studentDao) {
        //get list of students
        List<Student> students = studentDao.findAll();

        //dispLay the students list
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void readStudent(StudentDao studentDao) {
        //create a new student object
        System.out.println("creating a new student object...");
        Student tempStudent = new Student("Ahmed" , "Hegazy" , "hegazy@luv2code.com");

        //save the student object
        System.out.println("saving the student object...");
        studentDao.save(tempStudent);

        //display id of the saved student
        System.out.println("saved student id:" +  tempStudent.getId());

        //retrieve student data by using id
        System.out.println("finding student by id:" +  tempStudent.getId());
        Student readStd = studentDao.findById(tempStudent.getId());
        System.out.println("found student: " +  readStd);
    }


    private void createMultipleStudent(StudentDao studentDao) {
        //create 3 students
        System.out.println("creating 3 student objects...");
        Student tempStudent1 = new Student("Ali" , "Mohamed" , "ali@luv2code.com");
        Student tempStudent2 = new Student("Mohamed" , "Ahmed" , "mohamed@luv2code.com");
        Student tempStudent3 = new Student("Lobna" , "Mohamed" , "lobna@luv2code.com");

        //save students
        System.out.println("saving students...");
        studentDao.save(tempStudent1);
        studentDao.save(tempStudent2);
        studentDao.save(tempStudent3);
    }

    private void createStudent(StudentDao studentDao) {
        //create a new student object
        System.out.println("creating a new student object...");
        Student tempStudent = new Student("Ahmed" , "Hegazy" , "hegazy@luv2code.com");

        //save the student object
        System.out.println("saving the student object...");
        studentDao.save(tempStudent);

        //display id of the saved student
        System.out.println("saved student id:" +  tempStudent.getId());
    }
}
