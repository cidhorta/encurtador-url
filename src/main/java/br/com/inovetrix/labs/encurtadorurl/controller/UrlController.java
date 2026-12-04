package br.com.inovetrix.labs.encurtadorurl.controller;

import br.com.inovetrix.labs.encurtadorurl.model.UrlMapping;
import br.com.inovetrix.labs.encurtadorurl.service.UrlService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api")

public class UrlController {

    private final UrlService urlService;


    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/encurtar")
    public ResponseEntity<UrlMapping> encurtar(@RequestBody UrlRequest request){
        UrlMapping mapping = urlService.encurtarUrl(request.originalUrl());
        return ResponseEntity.status(HttpStatus.CREATED).body(mapping);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirecionar(@PathVariable String shortCode){
        UrlMapping mapping = urlService.obterUrlOriginal(shortCode);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(mapping.getOriginalUrl()));

        // retorno http 302 -  encontrado - para redirecionar.
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }


}
