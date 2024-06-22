package cz.mendelu.ea.projectTimetables.domain.type;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.is;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class TypeIntegrationTest {
    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @BeforeEach
    public void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.port = port;
    }

    @Test
    public void testGetAllTypes(){
        when()
                .get("/types")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].name", is("PosluchĂˇrna velkĂˇ"))
                .body("items[1].id", is(2))
                .body("items[1].name", is("UÄŤebna poÄŤĂ\u00ADtaÄŤovĂˇ"))
                .body("count", is(6));
    }


    @Test
    public void testGetById() {
        when()
                .get("/types/3")
                .then()
                .statusCode(200)
                .body("content.id", is(3))
                .body("content.name", is("LaboratoĹ™"));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/types/999")
                .then()
                .statusCode(404)
                .body("message", is("Type not found"));
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/types/e")
                .then()
                .statusCode(400);
    }

    @Test
    public void testAutocomplete(){
        when()
                .get("types/autocomplete?query=a")
                .then()
                .statusCode(200)
                .body("count", is(6));
    }

    @Test
    public void testAutocomplete_BadRequest(){
        when()
                .get("types/autocomplete?=a")
                .then()
                .statusCode(400);
    }

    @Test
    public void testAutocomplete_NoneParameter(){
        when()
                .get("types/autocomplete?query=")
                .then()
                .statusCode(200)
                .body("count", is(6));
    }
}
