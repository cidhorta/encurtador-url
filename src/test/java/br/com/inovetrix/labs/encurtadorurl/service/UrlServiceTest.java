package br.com.inovetrix.labs.encurtadorurl.service;

import br.com.inovetrix.labs.encurtadorurl.model.UrlMapping;
import br.com.inovetrix.labs.encurtadorurl.repository.UrlMappingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

public class UrlServiceTest {

    @Mock
    private UrlMappingRepository repository;

    @InjectMocks
    private UrlService service;

    @Test
    void deveEncurtarUrlComSucesso(){

        //Arrange - Preparação
        String urlOriginal = "https://www.inovetrix.com.br";

        UrlMapping mappingSalvo = new UrlMapping();
        mappingSalvo.setId(1L);
        mappingSalvo.setOriginalUrl(urlOriginal);
        mappingSalvo.setShortCode("1qaz2wsx");

        // Simula o banco de dados
        when(repository.save(any(UrlMapping.class))).thenReturn(mappingSalvo);

        // Ação
        UrlMapping resultado = service.encurtarUrl(urlOriginal);

        // Verificação
        assertNotNull(resultado);
        assertEquals("1qaz2wsx", resultado.getShortCode());
        assertEquals(urlOriginal, resultado.getOriginalUrl());
        assertEquals(1L, resultado.getId());
    }
}
