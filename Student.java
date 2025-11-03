package model;

import jakarta.persistence.*;

@Entity
@Table(name = "Student")
public class Student {
    @Id
    private int id;
    private String name;
    private String course;

    public Student() {}

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Getters/Setters
}
package model;

import jakarta.persistence.*;

@Entity
@Table(name = "Account")
public class Account {
    @Id
    private long accNo;
    private String holderName;
    private double balance;

    public Account() {}

    public Account(long accNo, String name, double balance) {
        this.accNo = accNo;
        this.holderName = name;
        this.balance = balance;
    }

    // Getters/Setters
}
package model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int tid;

    private long fromAcc;
    private long toAcc;
    private double amount;
    private Date date;

    // Getters/Setters
}
package dao;

import model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAO {

    @Autowired
    private SessionFactory factory;

    public void saveStudent(Student s) {
        Session session = factory.getCurrentSession();
        session.save(s);
    }

    public Student getStudent(int id) {
        return factory.getCurrentSession().get(Student.class, id);
    }
}
package dao;

import model.Account;
import model.Transaction;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public class AccountDAO {

    @Autowired
    private SessionFactory factory;

    public Account getAccount(long accNo) {
        return factory.getCurrentSession().get(Account.class, accNo);
    }

    public void updateAccount(Account acc) {
        factory.getCurrentSession().update(acc);
    }

    public void recordTransaction(long from, long to, double amt) {
        Session session = factory.getCurrentSession();
        session.save(new Transaction(0, from, to, amt, new Date()));
    }
}
package service;

import model.Student;
import dao.StudentDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    @Autowired
    private StudentDAO dao;

    @Transactional
    public void addStudent(Student s) {
        dao.saveStudent(s);
    }

    @Transactional
    public Student getStudent(int id) {
        return dao.getStudent(id);
    }
}
