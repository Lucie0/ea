package cz.mendelu.ea.projectTimetables.domain.scheduleAction;


import cz.mendelu.ea.projectTimetables.utils.AuthHelper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalTime;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.nullValue;

@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql("/test-data/cleanup.sql")
@Sql("/test-data/base-data.sql")
public class ScheduleActionIntegrationTest {


    private final static String BASE_URI = "http://localhost";

    @LocalServerPort
    private int port;

    @Autowired
    private AuthHelper auth;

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
                .body("items[0].teacherId", is(1))
                .body("items[0].subjectId", is(1))
                .body("items[0].classroomId", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is( "08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("items[1].id", is(2))
                .body("items[1].teacherId", is(1))
                .body("items[1].subjectId", is(1))
                .body("items[1].classroomId", is(2))
                .body("items[1].timeFrom", is("09:00:00"))
                .body("items[1].timeTo", is("09:45:00"))
                .body("items[1].dayOfWeek", is("MONDAY"))
                .body("count", is(5))
                .body("stats.averageDurationOfEvent", is("00:57:00"))
                .body("stats.totalHours", is("04:45:00"));
    }

    @Test
    public void testGetById() {
        when()
                .get("/scheduleActions/3")
        .then()
                .statusCode(200)
                .body("content.id", is(3))
                .body("content.teacherId", is(1))
                .body("content.subjectId", is(1))
                .body("content.classroomId", is(2))
                .body("content.timeFrom", is("10:00:00"))
                .body("content.timeTo", is("10:45:00"))
                .body("content.dayOfWeek", is("MONDAY"));
    }

    @Test
    public void testGetById_NotFound() {
        when()
                .get("/scheduleActions/999")
        .then()
                .statusCode(404)
                .body("message", is("ScheduleAction not found"));
    }

    @Test
    public void testGetById_BadRequest() {
        when()
                .get("/scheduleActions/e")
        .then()
                .statusCode(400);
    }


    @Test
    public void testDeleteById(){
        var user = auth.login("admin");
        given()
                .auth().oauth2(user)
        .when()
                .delete("scheduleActions/1")
                .then()
                .statusCode(204);

        when()
                .get("scheduleActions/1")
                .then()
                .statusCode(404)
                .body("message", is("ScheduleAction not found"));

    }
    @Test
    public void testDeleteById_Unauthorized(){
        when()
                .delete("scheduleActions/1")
                .then()
                .statusCode(401);
    }


    @Test
    public void testCreateNew(){
        var user = auth.login("admin");

        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 4);

        given()
                .auth().oauth2(user)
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
                .body("content.teacherId", is(1))
                .body("content.subjectId", is(1))
                .body("content.classroomId", is(1))
                .body("content.timeFrom", is("07:00:00"))
                .body("content.timeTo", is("07:50:00"))
                .body("content.dayOfWeek", is("THURSDAY"));
    }

    @Test
    public void testCreateNew_Unauthorized(){
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 4);

        given()
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
                .when()
                .post("/scheduleActions/")
                .then()
                .statusCode(401);
    }

    @Test
    public void testCreateNew_Forbidden(){
        var user = auth.login("teacher");
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 4);

        given()
                .auth().oauth2(user)
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
        .when()
                .post("/scheduleActions/")
         .then()
                .statusCode(403);
    }

    @Test
    public void testCreateNew_BadRequest(){
        var user = auth.login("admin");
        var newScheduleAction = new ScheduleActionRequest(null,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 4);

        given()
                .auth().oauth2(user)
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
        .when()
                .post("/scheduleActions/")
        .then()
                .statusCode(400);
    }

    @Test
    public void testCreateNew_BadRequest2(){
        var user = auth.login("admin");
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 0);

        given()
                .auth().oauth2(user)
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
                .when()
                .post("/scheduleActions/")
                .then()
                .statusCode(400);
    }

    @Test
    public void testCreateNew_BadRequest3(){
        var user = auth.login("admin");
        var newScheduleAction = new ScheduleActionRequest(1L,1L,1L, LocalTime.of(7,0), LocalTime.of(7,50), 8);

        given()
                .auth().oauth2(user)
                .contentType(ContentType.JSON)
                .body(newScheduleAction)
                .when()
                .post("/scheduleActions/")
                .then()
                .statusCode(400);
    }

    @Test
    public void testUpdate(){
        ScheduleActionRequest sa = new ScheduleActionRequest(1L,1L,1L,LocalTime.of(8,0), LocalTime.of(8,50), 4);

        given()
                .contentType(ContentType.JSON)
                .body(sa)
                .when()
                .put("scheduleActions/1")
                .then()
                .body("message", is(nullValue()))
                .statusCode(202);
    }

    @Test
    public void testUpdate_NotFound(){
        ScheduleActionRequest sa = new ScheduleActionRequest(1L,1L,1L,LocalTime.of(8,0), LocalTime.of(8,50), 4);

        given()
                .contentType(ContentType.JSON)
                .body(sa)
                .when()
                .put("scheduleActions/999")
                .then()
                .statusCode(404)
                .body("message", is("ScheduleAction not found"));
    }

    @Test
    public void testUpdate_BadRequest_TeacherNotAvailable(){
        ScheduleActionRequest sa = new ScheduleActionRequest(1L,1L,1L,LocalTime.of(9,0), LocalTime.of(9,50), 1);

        given()
                .contentType(ContentType.JSON)
                .body(sa)
                .when()
                .put("scheduleActions/1")
                .then()
                .statusCode(400)
                .body("message", is("Teacher is not available in this time."));
    }

    @Test
    public void testUpdate_BadRequest_ClassroomNotAvailable(){
        ScheduleActionRequest sa = new ScheduleActionRequest(2L,1L,1L,LocalTime.of(8,0), LocalTime.of(8,50), 1);

        given()
                .contentType(ContentType.JSON)
                .body(sa)
                .when()
                .put("scheduleActions/5")
                .then()
                .statusCode(400)
                .body("message", is("Classroom is not available in this time."));
    }

    @Test
    public void testUpdate_WrongTimeException(){
        ScheduleActionRequest sa = new ScheduleActionRequest(1L,1L,1L,LocalTime.of(10,0), LocalTime.of(8,50), 4);

        given()
                .contentType(ContentType.JSON)
                .body(sa)
                .when()
                .put("scheduleActions/1")
                .then()
                .body("message", is("Variable timeFrom must be before timeTo."))
                .statusCode(400);
    }

    @Test
    public void testGetByTeacherId(){
        when()
                .get("scheduleActions/by-teacher-id/1")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacherId", is(1))
                .body("items[0].subjectId", is(1))
                .body("items[0].classroomId", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is("08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("count", is(4));
    }

    @Test
    public void testGetByClassroomId(){
        when()
                .get("scheduleActions/by-classroom-id/1")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacherId", is(1))
                .body("items[0].subjectId", is(1))
                .body("items[0].classroomId", is(1))
                .body("items[0].timeFrom", is("08:00:00"))
                .body("items[0].timeTo", is( "08:45:00"))
                .body("items[0].dayOfWeek", is("MONDAY"))
                .body("count", is(2));
    }

    @Test
    public void testGetBySubjectId(){
        when()
                .get("scheduleActions/by-subject-id/1")
        .then()
                .statusCode(200)
                .body("items[0].id", is(1))
                .body("items[0].teacherId", is(1))
                .body("items[0].subjectId", is(1))
                .body("items[0].classroomId", is(1))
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
                .statusCode(404);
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
                .statusCode(404);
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
                .statusCode(404);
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
