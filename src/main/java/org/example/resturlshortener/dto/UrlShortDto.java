package org.example.resturlshortener.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UrlShortDto {
    private String shortedUrl;
}
