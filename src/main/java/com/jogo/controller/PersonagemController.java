package com.jogo.controller;

import ch.qos.logback.classic.Logger;
import com.jogo.config.customExceptions.PersonagemException;
import com.jogo.model.dto.PersonagemRequestDTO;
import com.jogo.model.dto.PersonagemResponseDTO;
import com.jogo.service.PersonagemService;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/personagens")
public class PersonagemController {

    Logger log = (Logger) LoggerFactory.getLogger(PersonagemController.class);
    // http://localhost:8080/swagger-ui/index.html

    private final PersonagemService personagemService;

    public PersonagemController(PersonagemService personagemService) {
        this.personagemService = personagemService;    }

    @PostMapping("/criar")
    public ResponseEntity<PersonagemResponseDTO> criar(@RequestBody PersonagemRequestDTO request) {
        try{
            PersonagemResponseDTO response = personagemService.criarPersonagem(request);
            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
            return ResponseEntity.created(uri).body(response);
        }catch(PersonagemException | IllegalArgumentException e){
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch(Exception e){
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/listar")
    public ResponseEntity<List<PersonagemResponseDTO>> listarTodos() {
        List<PersonagemResponseDTO> lista = personagemService.listarTodos();

        if(lista.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonagemResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(personagemService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonagemResponseDTO> atualizar(@PathVariable Long id, @RequestBody PersonagemRequestDTO request) {
        return ResponseEntity.ok(personagemService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        personagemService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
