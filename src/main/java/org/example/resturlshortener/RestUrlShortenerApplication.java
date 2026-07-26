package org.example.resturlshortener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RestUrlShortenerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestUrlShortenerApplication.class, args);
    }
}
