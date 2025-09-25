package com.mcp.mcp_course_demo;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpCourseDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpCourseDemoApplication.class, args);
	}

    @Bean
    public List<ToolCallback> rahulTools(CourseService courseService) {
        return List.of(
                ToolCallbacks.from(courseService));

    }

}
