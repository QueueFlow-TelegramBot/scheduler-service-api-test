package com.github.queueflow;

import com.github.javafaker.Faker;
import com.github.queueflow.config.Environment;
import com.github.queueflow.dto.CreateRoomDto;
import com.github.queueflow.model.Room;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.aeonbits.owner.ConfigCache;

import java.util.Random;

import static io.restassured.RestAssured.given;

public abstract class BaseTest {
    public static final String BASE_URI = ConfigCache.getOrCreate(Environment.class).baseUri();
    public static final RequestSpecification REQUEST_SPEC = new RequestSpecBuilder()
            .setBaseUri(BASE_URI)
            .setContentType(ContentType.JSON)
            .build()
            .filter(new AllureRestAssured());

    public static Room room;

    public static void createRoom() {
        room = given()
                .spec(REQUEST_SPEC)
                .body(new CreateRoomDto(
                        new Faker(new Random()).number().digits(9),
                        new Faker(new Random()).name().firstName(),
                        new Faker(new Random()).company().name()
                ))
        .when()
                .post("/rooms")
        .then()
                .statusCode(201)
                .extract()
                .as(Room.class);
    }
}
