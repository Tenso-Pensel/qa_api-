package specs;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static helpers.CustomAliLisener.withCustomTemplates;
import static io.restassured.RestAssured.with;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.notNullValue;

public class LoginSpecs {
    public static RequestSpecification loginRequestSpec = with()
            .log().uri()
            .log().headers()
            .log().body()
            .filter(new AllureRestAssured())
            .contentType(JSON)
            .baseUri("https://reqres.in")
            .basePath("/api");
    public static ResponseSpecification loginResponceSpec = new ResponseSpecBuilder()
        .log(LogDetail.STATUS)
        .log(LogDetail.BODY)
        .expectStatusCode(200)
        .expectBody("token", notNullValue())
        .build();
}
