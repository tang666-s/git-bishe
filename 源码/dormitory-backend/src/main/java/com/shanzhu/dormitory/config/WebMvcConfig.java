package com.shanzhu.dormitory.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

import java.io.File;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    public static final String UPLOAD_PATH =
            System.getProperty("user.dir") + "/src/main/resources/files/";

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(new JwtInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/admin/login",
                        "/stu/login",
                        "/dormManager/login",
                        "/files/**",
                        "/upload/**",
                        "/error"
                );
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        File dir = new File(UPLOAD_PATH);
        if (!dir.exists()) dir.mkdirs();

        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:" + UPLOAD_PATH + "/");
    }
}