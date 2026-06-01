package com.microservice.gateway.service.apiService;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.microservice.gateway.model.CourseReference;

@Service
public class CourseService {

    private final RestClient restClient;

    public CourseService(RestClient.Builder builder,
                         @Value("${services.course.base-url:http://localhost:8082}") String courseBaseUrl) {
        this.restClient = builder.baseUrl(courseBaseUrl).build();
    }

    public List<CourseReference> listAllCourses() {
        CourseReference[] items = restClient.get()
                .uri("/api/course")
                .retrieve()
                .body(CourseReference[].class);

        return items == null ? List.of() : Arrays.asList(items);
    }

    public CourseReference getCourseById(Long id) {
        return restClient.get()
                .uri("/api/course/{id}", id)
                .retrieve()
                .body(CourseReference.class);
    }

    public CourseReference createCourse(CourseReference item) {
        return restClient.post()
                .uri("/api/course")
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(CourseReference.class);
    }

    public CourseReference updateCourse(Long id, CourseReference item) {
        return restClient.put()
                .uri("/api/course/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(item)
                .retrieve()
                .body(CourseReference.class);
    }

    public void deleteCourse(Long id) {
        restClient.delete()
                .uri("/api/course/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
