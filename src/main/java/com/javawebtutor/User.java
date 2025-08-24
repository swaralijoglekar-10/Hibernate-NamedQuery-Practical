package com.javawebtutor;

import java.util.Date;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.NamedQuery;

@Entity

@NamedQuery(

        name = "User.findById",

        query = "SELECT u FROM User u WHERE u.id = :id"  // Or use the correct field name

)

public class User {

    @Id

    private int USER_ID;

    private String USERNAME;

    private String CREATED_BY;

    private Date CREATED_DATE;

    public User() {}

    public String getUsername() {

        return USERNAME;

    }

    public void setUsername(String username) {

        this.USERNAME = username;

    }

    public String getCreatedBy() {

        return CREATED_BY;

    }

    public void setCreatedBy(String createdBy) {

        this.CREATED_BY = createdBy;

    }

    public Date getCreatedDate() {

        return CREATED_DATE;

    }

    public void setCreatedDate(Date createdDate) {

        this.CREATED_DATE = createdDate;

    }

    public int getUserId() {

        return USER_ID;

    }

    public void setUserId(int userId) {

        this.USER_ID = userId;

    }

}
