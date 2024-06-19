package cz.mendelu.ea.projectTimetables.domain.scheduleAction;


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

import java.time.LocalTime;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.is;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class ScheduleActionIntegrationTest {


    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @BeforeEach
    public void configureRestAssured() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.port = port;
    }

    @Test
    public void testGetAll(){
        when()
                .get("/scheduleActions/")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacher_id", is(1))
                .body("items[0].subject_id", is(1))
                .body("items[0].classroom_id", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is( "08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("items[1].id", is(2))
                .body("items[1].teacher_id", is(1))
                .body("items[1].subject_id", is(1))
                .body("items[1].classroom_id", is(2))
                .body("items[1].timeFrom", is("09:00:00"))
                .body("items[1].timeTo", is("09:45:00"))
                .body("items[1].dayOfWeek", is("MONDAY"))
                .body("count", is(5));
    }

    @Test
    public void testGetById() {
        when()
                .get("/scheduleActions/3")
        .then()
                .statusCode(200)
                .body("content.id", is(3))
                .body("content.teacher_id", is(1))
                .body("content.subject_id", is(1))
                .body("content.classroom_id", is(2))
                .body("content.timeFrom", is("10:00:00"))
                .body("content.timeTo", is("10:45:00"))
                .body("content.dayOfWeek", is("MONDAY"));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/scheduleActions/999")
        .then()
                .statusCode(404);
        //todo test body message
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/scheduleActions/e")
        .then()
                .statusCode(400);
    }

//
//    // todo test DELETE scheduleActions
//    //  potreba smazat takovy predmet i ze vsech navazanych rozvrhovych akci
////    @DeleteMapping("/{id}")
////    @ResponseStatus(HttpStatus.NO_CONTENT)
////    @Valid
////    public void deleteSubject(@PathVariable String id) {
////        // Delete the user in this method with the id.
////    }

    @Test
    public void testCreateNew(){
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 4);

        given()
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
        .when()
                .post("/scheduleActions/")
        .then()
                .statusCode(201);

        when()
                .get("/scheduleActions/6")
        .then()
                .statusCode(200)
                .body("content.id", is(6))
                .body("content.teacher_id", is(1))
                .body("content.subject_id", is(1))
                .body("content.classroom_id", is(1))
                .body("content.timeFrom", is("07:00:00"))
                .body("content.timeTo", is("07:50:00"))
                .body("content.dayOfWeek", is("THURSDAY"));
    }

    @Test
    public void testCreateNew_BadRequest(){
        var newScheduleAction = new ScheduleActionRequest(null,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 4);

        given()
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
        .when()
                .post("/scheduleActions/")
        .then()
                .statusCode(400);
    }

    @Test
    public void testCreateNew_BadRequest2(){
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 0);

        given()
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
                .when()
                .post("/scheduleActions/")
                .then()
                .statusCode(400);
    }

    @Test
    public void testCreateNew_BadRequest3(){
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 8);

        given()
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
                .when()
                .post("/scheduleActions/")
                .then()
                .statusCode(400);
    }

    @Test
    public void testGetByTeacherId(){
        when()
                .get("scheduleActions/byTeacherId/1")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacher_id", is(1))
                .body("items[0].subject_id", is(1))
                .body("items[0].classroom_id", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is("08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("count", is(4));
    }

    @Test
    public void testGetByClassroomId(){
        when()
                .get("scheduleActions/byClassroomId/1")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacher_id", is(1))
                .body("items[0].subject_id", is(1))
                .body("items[0].classroom_id", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is( "08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("count", is(2));
    }

    @Test
    public void testGetBySubjectId(){
        when()
                .get("scheduleActions/bySubjectId/1")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacher_id", is(1))
                .body("items[0].subject_id", is(1))
                .body("items[0].classroom_id", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is( "08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("count", is(5));
    }

    @Test
    public void testWorkloadOfTeacher() {
        when()
                .get("scheduleActions/workload/teacher/1")
                .then()
                .statusCode(200)
                .body("content.workload", is("04:00:00"));
    }

    @Test
    public void testWorkloadOfTeacher_WrongId() {
        when()
                .get("scheduleActions/workload/teacher/999")
                .then()
                .statusCode(200)
                .body("content.workload", is("00:00:00"));
    }

    @Test
    public void testWorkloadOfClassroom() {
        when()
                .get("scheduleActions/workload/classroom/1")
        .then()
                .statusCode(200)
                .body("content.workload", is("02:30:00"));
    }

    @Test
    public void testWorkloadOfClassroom_WrongId() {
        when()
                .get("scheduleActions/workload/classroom/999")
                .then()
                .statusCode(200)
                .body("content.workload", is("00:00:00"));
    }

    @Test
    public void testWorkloadOfSubject() {
        when()
                .get("scheduleActions/workload/subject/1")
        .then()
                .statusCode(200)
                .body("content.workload", is("04:45:00"));
    }

    @Test
    public void testWorkloadOfSubject_WrongId() {
        when()
                .get("scheduleActions/workload/subject/999")
                .then()
                .statusCode(200)
                .body("content.workload", is("00:00:00"));
    }

    @Test
    public void testFreeTimeOfClassroom() {
        when()
                .get("scheduleActions/freetime/classroom/1")
        .then()
                .statusCode(200)
                .body("content.listOfFreeTimes[0].timeFrom", is("07:00:00"))
                .body("content.listOfFreeTimes[0].timeTo", is("08:00:00"))
                .body("content.listOfFreeTimes[0].dayOfWeek", is("MONDAY"));
    }

    @Test
    public void testFreeTimeOfTeacher() {
        when()
                .get("scheduleActions/freetime/teacher/1")
                .then()
                .statusCode(200)
                .body("content.listOfFreeTimes[0].timeFrom", is("07:00:00"))
                .body("content.listOfFreeTimes[0].timeTo", is("08:00:00"))
                .body("content.listOfFreeTimes[0].dayOfWeek", is("MONDAY"));
    }

}
