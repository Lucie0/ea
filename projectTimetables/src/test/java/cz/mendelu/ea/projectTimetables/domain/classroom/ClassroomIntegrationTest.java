package cz.mendelu.ea.projectTimetables.domain.classroom;


import cz.mendelu.ea.projectTimetables.domain.teacher.TeacherRequest;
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
public class ClassroomIntegrationTest {


    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @BeforeEach
    public void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.port = port;
    }

    @Test
    public void testGetAllClassrooms(){
        when()
                .get("/classrooms")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].specification", is("Q01"))
                .body("items[0].capacity", is(361))
                .body("items[0].type_id", is(1))
                .body("items[0].purpose_id", is(1))
                .body("count", is(78));
    }

    @Test
    public void testGetById() {
        when()
                .get("/classrooms/1")
        .then()
                .statusCode(200)
                .body("content.id", is(1))
                .body("content.specification", is("Q01"))
                .body("content.capacity", is(361))
                .body("content.type_id", is(1))
                .body("content.purpose_id", is(1));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/classrooms/999")
        .then()
                .statusCode(404)
                .body("message", is("Classroom not found"));
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/classrooms/e")
        .then()
                .statusCode(400);
    }

    @Test
    public void testDeleteById(){
        when()
                .delete("/classrooms/1")
       .then()
                .statusCode(204);

        // classroom deleted
        when()
                .get("/classrooms/1")
        .then()
                .statusCode(404)
                .body("message", is("Classroom not found"));

        //attached schedule actions deleted
        when()
                .get("scheduleActions/")
        .then()
                .statusCode(200)
                .body("count", is(3));
    }


    @Test
    public void testDeleteById_BadRequest(){
        when()
                .delete("/classrooms/e")
                .then()
                .statusCode(400);
    }

    @Test
    public void testUpdate(){
        ClassroomRequest c = new ClassroomRequest("updated", 1L, 1L, 361);

        given()
                .contentType(ContentType.JSON)
                .body(c)
                .when()
                .put("/classrooms/1")
                .then()
                .statusCode(202);

        when()
                .get("classrooms/1")
                .then()
                .statusCode(200)
                .body("content.specification", is("updated"))
                .body("content.type_id", is(1))
                .body("content.purpose_id", is(1))
                .body("content.capacity", is(361));
    }

    @Test
    public void testUpdate_BadRequest(){
        ClassroomRequest c = new ClassroomRequest(null, 1L, 1L, 361);

        given()
                .contentType(ContentType.JSON)
                .body(c)
                .when()
                .put("/classrooms/1")
                .then()
                .statusCode(400);

    }

    @Test
    public void testUpdate_NotFound(){
        ClassroomRequest c = new ClassroomRequest("updated", 1L, 1L, 361);

        given()
                .contentType(ContentType.JSON)
                .body(c)
                .when()
                .put("/classrooms/999")
                .then()
                .statusCode(404)
                .body("message", is("Classroom not found"));

    }
}
