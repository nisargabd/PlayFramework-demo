package repositories;

import models.Course;
import modules.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
import java.util.Optional;

public class CourseRepository {

    public List<Course> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        return em.createQuery("SELECT c FROM Course c", Course.class)
                .getResultList();
    }

    public Optional<Course> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        return Optional.ofNullable(em.find(Course.class, id));
    }

    public Course save(Course course) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        if (course.getId() == null) {
            em.persist(course);
        } else {
            course = em.merge(course);
        }
        tx.commit();

        return course;
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        Course course = em.find(Course.class, id);
        if (course != null) {
            em.remove(course);
        }
        tx.commit();
    }
}
