package service;

import java.util.Scanner;

import dao.StudentDAO;
import model.Student;

public class StudentService {

    Scanner sc = new Scanner(System.in);
    StudentDAO dao = new StudentDAO();

    public void addStudent() {

        Student s = new Student();

        System.out.print("Enter Name: ");
        s.setName(sc.next());

        System.out.print("Enter Age: ");
        s.setAge(sc.nextInt());

        System.out.print("Enter Course Id: ");
        s.setCourseId(sc.nextInt());

        dao.addStudent(s);
    }

    public void viewStudents() {
        dao.viewStudents();
    }

    public void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        dao.deleteStudent(id);
    }
}
