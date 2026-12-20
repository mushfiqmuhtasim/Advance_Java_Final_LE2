package org.example.config;

import org.example.service.CourseService;
import org.example.service.RegistrationService;
import org.example.service.ReportService;
import org.example.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReportConfig {

    @Bean
    public ReportService reportService(RegistrationService registrationService, StudentService studentService,
                                       CourseService courseService) {
        return new ReportService(registrationService, studentService, courseService);
    }
}
