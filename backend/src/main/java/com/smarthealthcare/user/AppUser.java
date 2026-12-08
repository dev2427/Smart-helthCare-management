package com.smarthealthcare.user;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="users") public class AppUser {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(name="full_name",nullable=false,length=120) private String fullName;
@Column(nullable=false,unique=true,length=180) private String email;
@Column(name="password_hash",nullable=false,length=100) private String passwordHash;
@Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Role role;
@Column(length=30) private String phone;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected AppUser(){} public AppUser(String n,String e,String p,Role r,String ph){fullName=n;email=e.toLowerCase().trim();passwordHash=p;role=r;phone=ph;}
public Long getId(){return id;} public String getFullName(){return fullName;} public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;} public Role getRole(){return role;} public String getPhone(){return phone;}
}
