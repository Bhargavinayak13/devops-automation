package com.example.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class User {
  @Id
  @GeneratedValue(strategy= GenerationType.IDENTITY)
  long xyz;


  @Column
  String username;

  @Column
  String email;

  @Column
  String password;

  public void setname(String name){
    this.username=name;
  }
  
  public void setemail(String e){
    this.email=e;
  }
  
  public void setpassword(String p){
    this.password=p;
  }
  public String getusername(){
    return this.username;
  }
  public String getPassword(){
    return this.password;
  }
  public String getemail(){
    return this.email;

}}
