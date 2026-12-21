package helpers;

import io.qameta.allure.restassured.AllureRestAssured;

public class CustomAliLisener {

private static final AllureRestAssured FILTER = new AllureRestAssured();
public static AllureRestAssured withCustomTemplates() {
    FILTER.setRequestAttachmentName("request.ftl");
    FILTER.setResponseAttachmentName("responce.ftl");
    return FILTER;
}

}


