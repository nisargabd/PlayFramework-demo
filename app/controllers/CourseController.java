package controllers;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import models.Course;
import play.libs.Json;
import play.mvc.Controller;
import play.mvc.Http;
import play.mvc.Result;
import services.CourseService;

import java.util.List;
import java.util.Optional;

@Singleton
public class CourseController extends Controller {
    private final CourseService service;

    @Inject
    public CourseController(CourseService service){
        this.service = service;
    }

    public Result listAll(Http.Request request){
        List<Course> courses = service.listAll();
        return ok(Json.toJson(courses));
    }

    public Result getById(Http.Request request, Long id){
        Optional<Course> course = service.getCourseById(id);
        if (course.isEmpty()) {
            return notFound("Course not found");
        }
        return ok(Json.toJson(course));
    }

    public Result create(Http.Request request) {
        Course course = Json.fromJson(
                request.body().asJson(), Course.class
        );

        Course saved = service.createCourse(course);
        return created(Json.toJson(saved));
    }

    public Result update(Http.Request request, Long id){
        Course update = Json.fromJson(
                request.body().asJson(), Course.class
        );
        Course course = service.updateCourse(update,id);
        if(course==null) return notFound("Course not found");
        return ok(Json.toJson(course));
    }

    public Result delete(Long id) {
        boolean deleted = service.deleteCourse(id);

        if (!deleted) {
            return notFound("Course not found");
        }

        return ok("Course deleted successfully");
    }
}