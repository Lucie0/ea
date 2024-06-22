package cz.mendelu.ea.projectTimetables.domain.subject;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.is;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class SubjectIntegrationTest {


    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @BeforeEach
    public void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.port = port;
    }

    @Test
    public void testGetAllSubjects(){
        when()
                .get("/subjects")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[1].id", is(2))
                .body("items[2].id", is(3))
                .body("items[3].id", is(4))
                .body("count", is(4));
    }

    @Test
    public void testGetById() {
        when()
                .get("/subjects/1")
        .then()
                .statusCode(200)
                .body("content.id", is(1))
                .body("content.name", is("sub1"))
                .body("content.code", is("EBC-SUB1"));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/subjects/999")
        .then()
                .statusCode(404)
                .body("message", is("Subject not found"));
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/subjects/e")
        .then()
                .statusCode(400);
    }

    @Test
    public void testCreateSubject() {
        var newSubject = new SubjectRequest("test_name", "test_code");

        given()
                .contentType(ContentType.JSON)
                .body(newSubject)
        .when()
                .post("/subjects")
        .then()
                .statusCode(201);

        when()
                .get("/subjects/5")
        .then()
                .statusCode(200)
                .body("content.id", is(5))
                .body("content.name", is("test_name"))
                .body("content.code", is("test_code"));
    }

    @Test
    public void testUpdate(){
        SubjectRequest subjectRequest = new SubjectRequest("update", "EBC-SUB1");

        given()
                .contentType(ContentType.JSON)
                .body(subjectRequest)
                .when()
                .put("subjects/1")
                .then()
                .statusCode(202);
    }
    @Test
    public void testUpdate_BadRequest(){
        SubjectRequest subjectRequest = new SubjectRequest(null, "EBC-SUB1");

        given()
                .contentType(ContentType.JSON)
                .body(subjectRequest)
                .when()
                .put("subjects/1")
                .then()
                .statusCode(400);
    }

    @Test
    public void testDeleteSubject(){
        when()
                .delete("subjects/1")
                .then()
                .statusCode(204);

        when()
                .get("subjects/1")
                .then()
                .statusCode(404);

        when()
                .get("scheduleActions/")
                .then()
                .statusCode(200)
                .body("count",is(0));
    }
}
