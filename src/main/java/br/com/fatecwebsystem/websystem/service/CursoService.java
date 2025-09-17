package br.com.fatecwebsystem.websystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fatecwebsystem.websystem.entity.Curso;
import br.com.fatecwebsystem.websystem.repository.CursoRepository;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    //Método para buscar todos os cursos
    public List<Curso> findAll(){
        return cursoRepository.findAll();
    }

    
}
