package services;

import jakarta.inject.Singleton;
import models.Course;
import repositories.CourseRepository;

import java.util.List;
import java.util.Optional;

@Singleton
public class CourseService{
    private final CourseRepository repo = new CourseRepository();

    public List<Course> listAll(){
        return repo.findAll();
    }

    public Optional<Course> getCourseById(Long id){
        return repo.findById(id);
    }

    public Course createCourse(Course course){
        return repo.save(course);
    }

    public Course updateCourse(Course course, Long id){
        Optional<Course> existing = repo.findById(id);
        if(existing.isEmpty()){
            return null;
        }
        Course updateCourse = existing.get();
        updateCourse.setName(course.getName());
        updateCourse.setDescription(course.getDescription());

        return repo.save(updateCourse);
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> existing = repo.findById(id);

        if (existing.isEmpty()) return false;

        repo.delete(id);
        return true;
    }

}