package org.example.resturlshortener.controllers;

import lombok.RequiredArgsConstructor;
import org.example.resturlshortener.dto.UrlShortDto;
import org.example.resturlshortener.dto.UrlShortenerPostDto;
import org.example.resturlshortener.exceptions.OriginalUrlNotFoundException;
import org.example.resturlshortener.services.UrlShortenerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("")
@RequiredArgsConstructor
public class UrlShortenerController {

    private final UrlShortenerService urlShortenerService;

    @PostMapping("")
    String shortUrl(@RequestBody UrlShortenerPostDto body) {

        String inputUrl = body.getUrl();

        return urlShortenerService.shortUrl(inputUrl);
    }

    @GetMapping("/{id}")
    ResponseEntity<String> retrieveOriginalUrl(@PathVariable String id) {
        try {
            UrlShortDto dto = urlShortenerService.retrieveOriginalUrl(id);
            return ResponseEntity.status(302).header("Location", String.valueOf(URI.create(dto.getShortedUrl()))).build();
        } catch (OriginalUrlNotFoundException e) {
            return ResponseEntity.status(400).body("url not found");
        }
    }
}
