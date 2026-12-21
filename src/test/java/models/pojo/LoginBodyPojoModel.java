package models.pojo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;


public class LoginBodyPojoModel {

    private String email, password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}


