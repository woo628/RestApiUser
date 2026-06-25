package com.example.restapiuser.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="TUSER")
public class UserEntity {

    @Id
    @Column(name = "USERID", length = 50, nullable = false)
    private String userid;

    @Column(name = "PASSWD", length = 100, nullable = false)
    private String passwd;

    @Column(name = "USERNAME", length = 100, nullable = false)
    private String username;

    @Column(name = "EMAIL", length = 200)
    private String email;

    @Column(name = "INDATE", nullable = false, updatable = false)
    private LocalDateTime indate;

    // 기본생성자
    public UserEntity() {}

    // 생성자
    public UserEntity(String userid, String passwd, String username, String email) {
        this.userid = userid;
        this.passwd = passwd;
        this.username = username;
        this.email = email;
    }

    @PrePersist
    public void prePersist() {
        if (this.indate == null) {
            this.indate = LocalDateTime.now();
        }
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public LocalDateTime getIndate() {
        return indate;
    }

    public void setIndate(LocalDateTime indate) {
        this.indate = indate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    @Override
    public String toString() {
        return "UserEntity{" +
                "userid='" + userid + '\'' +
                ", passwd='" + passwd + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", indate=" + indate +
                '}';
    }
}
