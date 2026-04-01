package com.github.queueflow;

import com.github.javafaker.Faker;
import com.github.queueflow.dto.CreateRoomDto;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class NewRoomTest extends BaseTest {
    @Test
    public static void createRoomTest() {
        given()
                .spec(REQUEST_SPEC)
                .body(new CreateRoomDto(
                        new Faker().number().digits(9),
                        new Faker().name().firstName(),
                        new Faker().company().name()
                ))
        .when()
                .post("/rooms")
        .then()
                .statusCode(201);
    }
}
