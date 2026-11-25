package com.senai.naruto.services;

import com.senai.naruto.entities.Personagem;
import com.senai.naruto.repositories.PersonagemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonagemService {

    private final PersonagemRepository personagemRepository;
    public PersonagemService(PersonagemRepository personagemRepository) {
        this.personagemRepository = personagemRepository;
    }

    public List<Personagem> mostrarPersonagem(){
        return personagemRepository.findAll();
    }

    public void addPersonagem (Personagem p){
        Personagem personagem = new Personagem(p.getNome(), p.getSexo(), p.getElemento(), p.getJinchuriki(), p.getKage(), p.getNukenin(), p.getVila());
        personagemRepository.save(personagem);
    }

    public void deletarPersonagem(int id){
        personagemRepository.deleteById(id);
    }

    @Transactional
    public void alterarPersonagem(int id, Personagem p){
        Personagem personagem = personagemRepository.getReferenceById(id);
        personagem.setNome(p.getNome());
        personagem.setSexo(p.getSexo());
        personagem.setElemento(p.getElemento());
        personagem.setVila(p.getVila());
        personagem.setJinchuriki(p.getJinchuriki());
        personagem.setKage(p.getKage());
        personagem.setNukenin(p.getNukenin());
    }
}
