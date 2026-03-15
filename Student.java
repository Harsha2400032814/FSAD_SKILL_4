package com.fsad;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

@Entity
@Table(name="student")

public class Student {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private int id;
private String name;
private String branch;

public Student() {}

public Student(String name, String branch) {
this.name = name;
this.branch = branch;
}

public int getId() {
return id;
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

}