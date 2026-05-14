package com.academy.celebrate.application.servlet.user.register;

public class RegistrationModel {
    private String name;
    private String surname;
    private String email;
    private String username;
    private String plainPassword;
    private String town;//Loznica[14]
    private String contact;

    public RegistrationModel() {
    }

    public RegistrationModel(String name,
                             String surname,
                             String email,
                             String username,
                             String password,
                             String town,
                             String contact) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.username = username;
        this.plainPassword = password;
        this.town = town;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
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

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPlainPassword() {
        return plainPassword;
    }

    public void setPlainPassword(String plainPassword) {
        this.plainPassword = plainPassword;
    }
}
