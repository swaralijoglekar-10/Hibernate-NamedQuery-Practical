package com.javawebtutor;

import org.hibernate.Session;

import java.util.List;


public class Test {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();


        List<User> userList = session.createNamedQuery("User.findById",User.class). setParameter("id", 1) .getResultList();

        for(User userObj : userList)
        {
            System.out.println("User Details displayed======>:::"+userObj.getUserId()+"======"+userObj.getUsername());
        }

    }
}