package com.springrest.springrest.services;

import com.springrest.springrest.dao.CourseDao;
import com.springrest.springrest.entities.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{

    @Autowired
            private CourseDao courseDao;

    //List<Course> li ;

    public CourseServiceImpl(){
//        li = new ArrayList<>();
//        li.add(new Course(123,"Java course","Best course for java"));
//        li.add(new Course(345,"maths","learn 1+2"));
    }
    @Override
    public List<Course> getCourses() {
//        return li;
        return courseDao.findAll();
    }

    @Override
    public Course getCourse(long courseId){
//        Course c = null;
//        for(Course co : li){
//            if(co.getId() == courseId){
//                c = co;
//                break;
//            }
//        }
//        return c;
        return courseDao.getReferenceById(courseId);
    }

    @Override
    public Course addCourse(Course course){
//        li.add(course);
//        return course;
        courseDao.save(course);
        return course;
    }

    @Override
    public Course updateCourse(Course course){
//        for(Course c : li){
//            if(c.getId() == course.getId()){
//                c.setTitle(course.getTitle());
//                c.setDescription(course.getDescription());
//                break;
//            }
//        }
        courseDao.save(course);
        return course;
    }

    @Override
    public void deleteCourse(long courseId) {
//        int cidx = -1;
//        Course co = null;
//        for(Course c : li){
//            cidx++;
//            if(c.getId() == courseId){
//                co = c;
//                li.remove(cidx);
//                break;
//            }
//        }
        courseDao.deleteById(courseId);
    }
}
