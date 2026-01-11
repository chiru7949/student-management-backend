package model;

public class Student {

    private Integer id;
    private String name;
    private String email;
    private Integer age;
    private String branch;


    public Student(Integer id, String name, String email, Integer age, String branch) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.branch = branch;

    }
    public Student(String name, String email, Integer age, String branch) {
        this(null,name,email, age, branch);
    }

    // setter getter

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", email=" + email + ", age=" + age  + ", branch=" + branch + "]";

    }
}
