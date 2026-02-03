package com.vti.entity;

public class User {
    private int id;
    private String fullName;
    private String email;
    private String password;
    private Integer expInYear;
    private String proSkil;
    private int projectId;
    private Role role;

    public User(String fullName, String email, String password, Integer expInYear, String proSkil, int projectId, Role role) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.expInYear = expInYear;
        this.proSkil = proSkil;
        this.projectId = projectId;
        this.role = role;
    }

    public User(int id, String fullName, String email, String password, Integer expInYear, String proSkil, int projectId, Role role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.expInYear = expInYear;
        this.proSkil = proSkil;
        this.projectId = projectId;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Integer getexpInYear() {
        return expInYear;
    }

    public void setexpInYear(Integer expInYear) {
        this.expInYear = expInYear;
    }

    public String getproSkil() {
        return proSkil;
    }

    public void setproSkil(String proSkil) {
        this.proSkil = proSkil;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", expInYear=" + expInYear +
                ", proSkil='" + proSkil + '\'' +
                ", projectId=" + projectId +
                ", role=" + role +
                '}';
    }
}
