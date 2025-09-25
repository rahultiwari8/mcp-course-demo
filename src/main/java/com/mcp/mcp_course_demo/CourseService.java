package com.mcp.mcp_course_demo;


import jakarta.annotation.PostConstruct;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private static final Logger log = LoggerFactory.getLogger(CourseService.class);
    private List<Course> courses = new ArrayList<>();

    @Tool(
            description = "Get all available courses",
            name = "dv_getAllCourses"
    )
    public List<Course> getCourses()
    {
        log.info("fetching all courses");
        return courses;
    }

    @Tool(
            description = "Get single first available_courses",
            name = "dv_getCourseBySingleTitle"
    )
    public Course returnSingleCourse(String title)
    {
        log.info("fetching a single course");
        return courses.stream()
                .filter(course -> course.title().equalsIgnoreCase(title))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("course not found"));
    }

    @PostConstruct
    public void init() {
        courses.addAll(List.of(
                new Course("building microservices with spring boot", "https://mcp.dev/microservices"),
                new Course("learn kubernetes", "https://mcp.dev/kubernetes"),
                new Course("learn docker", "https://mcp.dev/docker"
        )));
    }
}
