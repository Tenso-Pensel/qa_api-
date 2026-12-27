import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.specification.ResponseSpecification;
import models.pojo.LoginBodyPojoModel;
import models.pojo.LoginResponsePojoModel;
import models.lambok.LoginBodyLombokModel;
import models.lambok.LoginResponseLombokModel;
import org.junit.jupiter.api.Test;

import static helpers.CustomAliLisener.withCustomTemplates;
import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.hamcrest.Matchers.is;
import static specs.LoginSpecs.loginRequestSpec;
import static specs.LoginSpecs.loginResponceSpec;


public class RegresInExtendedTest {


    @Test
    void loginPojoTest() {
        //создали обьект как с PageObject
        LoginBodyPojoModel data = new LoginBodyPojoModel();
        data.setEmail("eve.holt@reqres.in");
        data.setPassword("cityslicka");
        //
        LoginResponsePojoModel response = given()
                .log().uri()
                .log().headers()
                .log().body()
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://reqres.in/api/login")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .extract().as(LoginResponsePojoModel.class);

        assertThat(response.getToken()).isEqualTo("QpwL5tke4Pnpja7X4");
    }

    @Test
    void loginWithLombokTest() {
        //создали обьект как с PageObject
        LoginBodyLombokModel data = new LoginBodyLombokModel();
        data.setEmail("eve.holt@reqres.in");
        data.setPassword("cityslicka");
        //
        LoginResponseLombokModel response = given()
                .log().uri()
                .log().headers()
                .log().body()
                .filter(new AllureRestAssured())
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://reqres.in/api/login")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .extract().as(LoginResponseLombokModel.class);

        assertThat(response.getToken()).isEqualTo("QpwL5tke4Pnpja7X4");
    }


    @Test
    void loginWithCustomTest() {
        //создали обьект как с PageObject
        LoginBodyLombokModel data = new LoginBodyLombokModel();
        data.setEmail("eve.holt@reqres.in");
        data.setPassword("cityslicka");
        //
        LoginResponseLombokModel response = given()
                .log().uri()
                .log().headers()
                .log().body()
                .filter(new AllureRestAssured())
                .contentType(JSON)
                .body(data)
                .when()
                .post("https://reqres.in/api/login")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .extract().as(LoginResponseLombokModel.class);

        assertThat(response.getToken()).isEqualTo("QpwL5tke4Pnpja7X4");
    }
    @Test
    void loginBodySpecsTest() {
        //создали обьект как с PageObject
        LoginBodyLombokModel data = new LoginBodyLombokModel();
        data.setEmail("eve.holt@reqres.in");
        data.setPassword("cityslicka");
        //
        LoginResponseLombokModel response =
                step("Get authorization data", () ->
                given (loginRequestSpec)
                .body(data)
                .when()
                .post("/login")
                .then()
                .spec(loginResponceSpec)
                .log().status()
                .log().body()
                .statusCode(200)
                .extract().as(LoginResponseLombokModel.class));
step("Verification authorization responce", () ->
        assertThat(response.getToken()).isEqualTo("QpwL5tke4Pnpja7X4"));
    }
}



