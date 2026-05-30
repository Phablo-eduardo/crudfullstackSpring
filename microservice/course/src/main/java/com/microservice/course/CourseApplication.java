package com.microservice.course;

import com.microservice.course.model.Course;
import com.microservice.course.repository.CourseRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CourseApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadCourseData(CourseRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.saveAll(List.of(
					createCourse("Mathematics", 60),
					createCourse("Physics", 45),
					createCourse("Software Engineering", 90),
					createCourse("Biology", 50),
					createCourse("Chemistry", 55)
				));
			}
		};
	}

	private Course createCourse(String name, int hours) {
		Course course = new Course();
		course.setName(name);
		course.setAcademicHours(hours);
		return course;
	}

}
