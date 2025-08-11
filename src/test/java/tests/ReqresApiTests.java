package tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqresApiTests {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void testGetUsers() {
        given()
            .when()
            .get("/users?page=2")
            .then()
            .statusCode(200)
            .body("data", not(empty()));
    }

    @Test
    public void testCreateUser() {
        String requestBody = "{ "name": "Gul", "job": "QA Engineer" }";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .when()
            .post("/users")
            .then()
            .statusCode(201)
            .body("name", equalTo("Gul"))
            .body("job", equalTo("QA Engineer"));
    }

    @Test
    public void testUpdateUser() {
        String requestBody = "{ "name": "Gul", "job": "Senior QA Engineer" }";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .when()
            .put("/users/2")
            .then()
            .statusCode(200)
            .body("job", equalTo("Senior QA Engineer"));
    }

    @Test
    public void testDeleteUser() {
        given()
            .when()
            .delete("/users/2")
            .then()
            .statusCode(204);
    }
}
