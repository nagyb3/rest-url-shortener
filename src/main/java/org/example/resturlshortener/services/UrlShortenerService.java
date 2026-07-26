package org.example.resturlshortener.services;

import lombok.RequiredArgsConstructor;
import org.example.resturlshortener.dto.UrlShortDto;
import org.example.resturlshortener.entities.UrlShort;
import org.example.resturlshortener.exceptions.OriginalUrlNotFoundException;
import org.example.resturlshortener.repositories.UrlShortRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UrlShortenerService {

    private final UrlShortRepository urlShortRepository;
    private String apiBaseUrl = System.getenv().getOrDefault("API_BASE_URL", "http://localhost:8080");

    public String shortUrl(String originalUrl) {
        UrlShort newUrlShort = new UrlShort();

        newUrlShort.setOriginalUrl(originalUrl);

        UrlShort saved = urlShortRepository.save(newUrlShort);

        return apiBaseUrl + "/" + saved.getId();
    }

    @Cacheable(value = "shortenerUrl", key = "#id")
    public UrlShortDto retrieveOriginalUrl(String id) throws OriginalUrlNotFoundException {
        Optional<UrlShort> result = urlShortRepository.findById(UUID.fromString(id));

        if (result.isPresent()) {
            return UrlShortDto.builder()
                    .shortedUrl(result.get().getOriginalUrl()).build();
        } else {
            throw new OriginalUrlNotFoundException();
        }
    }
}
