package br.com.fatecwebsystem.websystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fatecwebsystem.websystem.dto.AlunoTelefone;
import br.com.fatecwebsystem.websystem.entity.Aluno;
import br.com.fatecwebsystem.websystem.repository.AlunoRepository;

@Service
public class AlunoService {

    // Injeção de dependência do repositório de Alunos
    @Autowired
    private AlunoRepository alunoRepository;

    // Método para salvar um aluno
    public Aluno save(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    // Método para listar todos os alunos
    public List<Aluno> findAll() {
        return alunoRepository.findAll();
    }

    // Método para excluir um aluno pelo ID
    public void deleteById(Integer id) {
        alunoRepository.deleteById(id);
    }

    // Método para buscar o aluno pelo ID
    public Aluno findById(Integer id) {
        return alunoRepository.findById(id).orElse(null);
    }

    // Método para buscar nome e telefone dos alunos
    public List<AlunoTelefone> buscarNomesETelefone(){
        return alunoRepository.buscarNomesETelefone();
    }

}
