package org.example.dto.response;

import org.example.domain.Course;

public record CourseResponse(Long id, String courseCode, String courseName, Integer credit, String semester) {

    public static CourseResponse from(Course course) {
        return new CourseResponse(course.getId(), course.getCourseCode(), course.getCourseName(),
                course.getCredit(), course.getSemester());
    }
}
