package model;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // nazwa tabeli w users.db – dostosuj, jeśli jest inna
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // jeśli id jest AUTOINCREMENT
    private int id;

    private String firstName;
    private String lastName;
    private String email;

    public User() {
        // wymagany przez JPA
    }

    public User(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId() {return id;}
    public String getFirstName() {return firstName;}
    public String getLastName() {return lastName;}
    public String getEmail() {return email;}
    public void setId(int id) {this.id = id;}
    public void setFirstName(String firstName) {this.firstName = firstName;}
    public void setLastName(String lastName) {this.lastName = lastName;}
    public void setEmail(String email) {this.email = email;}

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", firstName=" + firstName + ", lastName=" + lastName
                + ", email=" + email + '}';
    }
}
