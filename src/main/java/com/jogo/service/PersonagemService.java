package com.jogo.service;

import com.jogo.model.Constantes.Constantes;
import com.jogo.config.customExceptions.PersonagemException;
import com.jogo.model.dto.PersonagemRequestDTO;
import com.jogo.model.dto.PersonagemResponseDTO;
import com.jogo.model.PersonagemEntity;
import com.jogo.repository.PersonagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonagemService {
    private final PersonagemRepository repository;

    public PersonagemService(PersonagemRepository repository){
        this.repository = repository;
    }

    public PersonagemResponseDTO criarPersonagem(PersonagemRequestDTO dto) throws PersonagemException {

        if(dto==null){
            throw new IllegalArgumentException("DTO VAZIO");
        }
        if(!Constantes.CLASSES_SET.contains(dto.nome().toUpperCase())){
            throw new PersonagemException("Tropa inválida para a vila.");
        }

        // objeto a menos na memória :PersonagemEntity entity = new PersonagemEntity(null, dto.nome(), dto.classe(), dto.nivel(), dto.pontosDeVida());
        // PersonagemEntity salva = repository.save(new PersonagemEntity(null, dto.nome(), dto.classe(), dto.nivel(), dto.pontosDeVida()));
        return convertParaDTO(repository.save(new PersonagemEntity(null, dto.nome(), dto.classe(), dto.nivel(), dto.pontosDeVida())));
    }

    public List<PersonagemResponseDTO> listarTodos(){
        return repository.findAll().stream()
            .map(this::convertParaDTO)
            .collect(Collectors.toList());
    }

    public PersonagemResponseDTO buscarPorId(Long id){
        PersonagemEntity entity = repository.findById(id
            ).orElseThrow(() -> new RuntimeException("Tropa não encontrada no acampamento!"));
        return convertParaDTO(entity);
    }

    public PersonagemResponseDTO atualizar(Long id, PersonagemRequestDTO dto){
        PersonagemEntity existente = repository.findById(id
        ).orElseThrow(() -> new RuntimeException("Tropa não encontrada!"));

        if (Constantes.CLASSES_SET.contains(dto.nome().toUpperCase())) {
            existente.setNome(dto.nome());
            existente.setClasse(dto.classe());
            existente.setNivel(dto.nivel());
            existente.setPontosDeVida(dto.pontosDeVida());

            PersonagemEntity atualizada = repository.save(existente);
            return convertParaDTO(atualizada);
        }
        
        return null;
    }

    public void deletar(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Tropa não encontrada!");
        }
        repository.deleteById(id);

    }

    private PersonagemResponseDTO convertParaDTO(PersonagemEntity entity){
        return new PersonagemResponseDTO(
            entity.getId(),
            entity.getNome(),
            entity.getClasse(),
            entity.getNivel(),
            entity.getPontosDeVida()
        );
    }
}