package com.example.student_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;

@Configuration
public class PaginationConfig {
    public PageableHandlerMethodArgumentResolverCustomizer pageableCustomizer() {
       return resolver ->{
           resolver.setFallbackPageable(PageRequest.of(0, 10, Sort.by("id").descending()));
           resolver.setMaxPageSize(50);
           resolver.setOneIndexedParameters(false);
       };

    }
}
