package cz.mendelu.ea.projectTimetables.domain.teacher;


import cz.mendelu.ea.projectTimetables.domain.subject.SubjectRequest;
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
import static org.hamcrest.Matchers.is;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class TeacherIntegrationTest {


    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @BeforeEach
    public void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.port = port;
    }

    @Test
    public void testGetAllTeachers(){
        when()
                .get("/teachers")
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
                .get("/teachers/1")
        .then()
                .statusCode(200)
                .body("content.id", is(1))
                .body("content.firstName", is("Ddd"))
                .body("content.lastName", is("DDd"));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/teachers/999")
        .then()
                .statusCode(404)
                .body("message", is("Teacher not found"));
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/teachers/e")
        .then()
                .statusCode(400);
    }

    @Test
    public void testCreateTeacher() {
        var newTeacher = new TeacherRequest("test_first_name", "test_last_name");

        given()
                .contentType(ContentType.JSON)
                .body(newTeacher)
        .when()
                .post("/teachers")
        .then()
                .statusCode(201 );

        when()
                .get("/teachers/5")
        .then()
                .statusCode(200)
                .body("content.id", is(5))
                .body("content.firstName", is("test_first_name"))
                .body("content.lastName", is("test_last_name"));
    }

    @Test
    public void testCreateTeacher_BadRequest() {
        var newTeacher = new TeacherRequest(null, "test_last_name");

        given()
                .contentType(ContentType.JSON)
                .body(newTeacher)
                .when()
                .post("/teachers")
                .then()
                .statusCode(400);
    }

    @Test
    public void testUpdate(){
        TeacherRequest teacherRequest = new TeacherRequest("updated", "updated");

        given()
                .contentType(ContentType.JSON)
                .body(teacherRequest)
                .when()
                .put("teachers/1")
                .then()
                .statusCode(202);

        when()
                .get("teachers/1")
                .then()
                .statusCode(200)
                .body("content.firstName", is("updated"))
                .body("content.lastName", is("updated"));
    }
    @Test
    public void testUpdate_BadRequest(){
        TeacherRequest teacherRequest = new TeacherRequest(null, "updated");

        given()
                .contentType(ContentType.JSON)
                .body(teacherRequest)
                .when()
                .put("teachers/1")
                .then()
                .statusCode(400);

    }

    @Test
    public void testUpdate_NotFound(){
        TeacherRequest teacherRequest = new TeacherRequest("updated", "updated");

        given()
                .contentType(ContentType.JSON)
                .body(teacherRequest)
                .when()
                .put("teachers/999")
                .then()
                .statusCode(404);

    }

    @Test
    public void testDeleteTeacher(){
        when()
                .delete("/teachers/1")
                .then()
                .statusCode(204);

        // teacher deleted
        when()
                .get("/teachers/1")
                .then()
                .statusCode(404)
                .body("message", is("Teacher not found"));

        //attached schedule actions deleted
        when()
                .get("scheduleActions/")
                .then()
                .statusCode(200)
                .body("count", is(1));
    }

    @Test
    public void testDeleteById_BadRequest(){
        when()
                .delete("/teachers/e")
                .then()
                .statusCode(400);
    }

}
