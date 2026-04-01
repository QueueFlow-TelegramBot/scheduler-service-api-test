package com.github.queueflow;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

public class ExistingRoomTest extends BaseTest {
    @BeforeMethod
    public static void setup() {
        createRoom();
    }

    @Test
    public static void getRoomsByIdTest() {
        given()
                .spec(REQUEST_SPEC)
        .when()
                .get("/rooms/{id}", room.getRoomId())
        .then()
                .statusCode(200);
    }

    @Test
    public static void getRoomsByCreatorIdTest() {
        given()
                .spec(REQUEST_SPEC)
                .queryParam("creator_id", room.getCreatorId())
        .when()
                .get("/rooms")
        .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }
}
