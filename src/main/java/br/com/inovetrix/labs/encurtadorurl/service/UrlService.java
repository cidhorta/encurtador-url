package br.com.inovetrix.labs.encurtadorurl.service;

import br.com.inovetrix.labs.encurtadorurl.model.UrlMapping;
import br.com.inovetrix.labs.encurtadorurl.repository.UrlMappingRepository;
import br.com.inovetrix.labs.encurtadorurl.exception.UrlNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UrlService {

    private final UrlMappingRepository repository;

    // injeção de depencia via construtor
    public UrlService(UrlMappingRepository repository){
        this.repository = repository;
    }

    // para MVP -. gerara codigo unico usando UUID com 8 primeiros caracteres
    public UrlMapping encurtarUrl(String originalUrl){
        String shortCode = UUID.randomUUID().toString().substring(0,8);

        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        mapping.setShortCode(shortCode);
        mapping.setCreatedAt(LocalDateTime.now());

        return repository.save(mapping);
    }

    public UrlMapping obterUrlOriginal(String shortCode){
        return repository.findByShortCode(shortCode).orElseThrow(() -> new UrlNotFoundException("URL não encontrada para o código" +shortCode));
    }
}
