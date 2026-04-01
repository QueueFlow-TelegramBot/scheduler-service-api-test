package com.github.queueflow;

import com.github.javafaker.Faker;
import com.github.queueflow.dto.JoinRoomDto;
import com.github.queueflow.dto.NextInRoomDto;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class RoomUserTest extends BaseTest {
    @BeforeMethod
    public static void setup() {
        createRoom();

        given()
                .spec(REQUEST_SPEC)
                .body(new JoinRoomDto(
                        new Faker(new Random()).number().digits(9),
                        new Faker(new Random()).name().firstName()
                ))
                .pathParam("id", room.getRoomId())
        .when()
                .post("/rooms/{id}/join")
        .then()
                .statusCode(200);
    }

    @Test
    public static void roomUserJoinTest() {
        given()
                .spec(REQUEST_SPEC)
                .body(new JoinRoomDto(
                        new Faker(new Random()).number().digits(9),
                        new Faker(new Random()).name().firstName()
                ))
                .pathParam("id", room.getRoomId())
        .when()
                .post("/rooms/{id}/join")
        .then()
                .statusCode(200)
                .body("position", equalTo(2));
    }

    @Test
    public static void roomUserNextTest() {
        given()
                .spec(REQUEST_SPEC)
                .body(new NextInRoomDto(room.getCreatorId()))
                .pathParam("id", room.getRoomId())
        .when()
                .post("/rooms/{id}/next")
        .then()
                .statusCode(200)
                .body("position_served", equalTo(1));
    }
}
