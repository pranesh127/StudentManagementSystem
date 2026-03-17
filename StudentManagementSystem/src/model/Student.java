package model;

public class Student {

    private int id;
    private String name;
    private int age;
    private int courseId;

    public Student() {}

    public Student(int id, String name, int age, int courseId) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.courseId = courseId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
}
