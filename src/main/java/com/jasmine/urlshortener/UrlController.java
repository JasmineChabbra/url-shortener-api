package com.jasmine.urlshortener;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;
@RestController
@RequestMapping("/api")
public class UrlController {
   private final UrlRepository urlRepository;
   UrlController(UrlRepository urlRepository){
    this.urlRepository = urlRepository;
   }
    // Shorten a URL
    @PostMapping("/shorten")
    public ResponseEntity<Url> shortenUrl(@RequestParam String originalUrl) {
        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(UUID.randomUUID().toString().substring(0, 6));
        urlRepository.save(url);
        return ResponseEntity.ok(url);
    }
    @GetMapping("/test")
public String test() {
    return "Controller is working!";
}
     // Redirect to original URL
    @GetMapping("/{shortCode}")
    public ResponseEntity<String> redirect(@PathVariable String shortCode) {
        Optional<Url> url = urlRepository.findByShortCode(shortCode);
        if (url.isPresent()) {
            return ResponseEntity.ok(url.get().getOriginalUrl());
        }
        return ResponseEntity.notFound().build();
    }
}
