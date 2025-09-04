package com.example.sqlitedatadisplay;

public class Student {

    // private variables
    int _id;
    String _name;
    String _surname;
    String _date_of_birth;

    // Empty constructor
    public Student() {
    }

    // constructor
    public Student(int id, String name, String surname, String dateOfBirth) {
        this._id = id;
        this._name = name;
        this._surname = surname;
        this._date_of_birth = dateOfBirth;
    }

    // constructor
    public Student(String name, String surname, String dateOfBirth) {
        this._name = name;
        this._surname = surname;
        this._date_of_birth = dateOfBirth;
    }

    // getting ID
    public int getId() {
        return this._id;
    }

    // setting id
    public void setId(int id) {
        this._id = id;
    }

    // getting name
    public String getName() {
        return this._name;
    }

    // setting name
    public void setName(String name) {
        this._name = name;
    }

    // getting surname
    public String getSurname() {
        return this._surname;
    }

    // setting surname
    public void setSurname(String surname) {
        this._surname = surname;
    }

    // getting date of birth
    public String getDateOfBirth() {
        return this._date_of_birth;
    }

    // setting date of birth
    public void setDateOfBirth(String dateOfBirth) {
        this._date_of_birth = dateOfBirth;
    }
}
