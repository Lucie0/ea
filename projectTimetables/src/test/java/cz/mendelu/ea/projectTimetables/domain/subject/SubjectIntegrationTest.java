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

//    @Test
//    public void testGetById() {
//        when()
//                .get("/fearhouses/1")
//                .then()
//                .statusCode(200)
//                .body("content.id", is(1))
//                .body("content.name", is("FearHouse"))
//                .body("content.ghostIds", containsInAnyOrder("292a485f-a56a-4938-8f1a-bbbbbbbbbbb1", "292a485f-a56a-4938-8f1a-bbbbbbbbbbb2"));
//    }

//    //
//    //- GET seznamy
//    @GetMapping(value = "", produces = "application/json")
//    @Valid
//    public ArrayResponse<SubjectResponse> getAllSubjects() {
//        return ArrayResponse.of(
//                subjectService.getAllSubjects(),
//                SubjectResponse::new
//        );
//    }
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
//
//    @GetMapping(value = "/{id}", produces = "application/json")
//    @Valid
//    public ObjectResponse<SubjectResponse> getSubjectById(@PathVariable Long id){
//        Subject subject = subjectService.getSubjectById(id).orElseThrow(NotFoundException::new);
//        return ObjectResponse.of(
//                subject,
//                SubjectResponse::new
//        );
//    }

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
                .statusCode(404);
        // todo test body message
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/subjects/e")
        .then()
                .statusCode(400);
    }

//
//    @PostMapping(value = "", produces = "application/json")
//    @ResponseStatus(HttpStatus.CREATED)
//    @Valid
//    public ObjectResponse<SubjectResponse> createSubject(@RequestBody @Valid SubjectRequest subjectRequest){
//        Subject subject = new Subject();
//        subjectRequest.toSubject(subject, subjectService);
//        return ObjectResponse.of(
//                subject,
//                SubjectResponse::new
//        );
//    }

    //@Test
    //    public void testCreateAccount_BadRequest() {
    //        var newStudent = new AccountRequest(null, "New account");
    //
    //        given()
    //                .contentType(ContentType.JSON)
    //                .body(newStudent)
    //        .when()
    //                .post("/accounts")
    //        .then()
    //                .statusCode(400);
    //    }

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
//
//    // todo DELETE Subject
//    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
////    @DeleteMapping("/{id}")
////    @ResponseStatus(HttpStatus.NO_CONTENT)
////    @Valid
////    public void deleteSubject(@PathVariable String id) {
////        // Delete the user in this method with the id.
////    }
}
