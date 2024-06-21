package cz.mendelu.ea.projectTimetables.domain.purpose;


import cz.mendelu.ea.projectTimetables.domain.classroom.ClassroomRequest;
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
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.is;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class PurposeIntegrationTest {


    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @BeforeEach
    public void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.port = port;
    }

    @Test
    public void testGetAllPurposes(){
        when()
                .get("/purposes")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].name", is("101 - PosluchĂˇrna"))
                .body("items[1].id", is(2))
                .body("items[1].name", is("102 - CviÄŤebna"))
                .body("count", is(6));
    }


    @Test
    public void testGetById() {
        when()
                .get("/purposes/6")
                .then()
                .statusCode(200)
                .body("content.id", is(6))
                .body("content.name", is("134 - Knihovna"));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/purposes/999")
                .then()
                .statusCode(404)
                .body("message", is("Purpose not found"));
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/purposes/e")
                .then()
                .statusCode(400);
    }

    @Test
    public void testAutocomplete(){
        when()
                .get("purposes/autocomplete?query=a")
                .then()
                .statusCode(200)
                .body("count", is(6));
    }

    @Test
    public void testAutocomplete_BadRequest(){
        when()
                .get("purposes/autocomplete?=a")
                .then()
                .statusCode(400);
    }

    @Test
    public void testAutocomplete_NoneParameter(){
        when()
                .get("purposes/autocomplete?query=")
                .then()
                .statusCode(200)
                .body("count", is(6));
    }
}
