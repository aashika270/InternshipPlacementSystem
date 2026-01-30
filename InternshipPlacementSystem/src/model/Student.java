package model;

public class Student {
    private int id;
    private String name;
    private String branch;
    private String email;
    private String phone;

    public Student() {
    }

    public Student(int id, String name, String branch, String email, String phone) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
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

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", branch=" + branch + ", email=" + email + ", phone=" + phone
                + "]";
    }
}
