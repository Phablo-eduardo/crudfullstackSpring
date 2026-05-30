package com.microservice.discipline.service.courseServices;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;
import java.util.List;
import com.microservice.discipline.model.CourseReference;

@Service
public class CourseService {
    private final RestClient restClient;

    public CourseService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("http://localhost:8081/api/courses").build();
    }

    public List<CourseReference> listAllCourses() {
        return restClient.get()
                .retrieve()
                .body(new ParameterizedTypeReference<List<CourseReference>>() {});
    }
}