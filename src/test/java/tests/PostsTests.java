package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostsTests extends BaseTest {

    @Test
    public void getPostById_shouldReturn200() {

        given()
                .pathParam("id", 1)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", notNullValue());
    }

    @Test
    public void getAllPosts_shouldReturnList() {

        given()
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    public void createPost_shouldReturn201() {

        String body = """
            {
                "title": "QA REST Assured post",
                "body": "Testing API automation",
                "userId": 1
            }
        """;

        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("QA REST Assured post"));
    }

    @Test
    public void deletePost_shouldReturn200() {

        given()
                .pathParam("id", 1)
                .when()
                .delete("/posts/{id}")
                .then()
                .statusCode(200);
    }
}
