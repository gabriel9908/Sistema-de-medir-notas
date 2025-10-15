package com.example.modernapp;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {
    private final List<Aluno> alunos = new ArrayList<>();

    public AlunoService() {
        alunos.add(new Aluno("Alane Costa", new double[]{7.5, 8.0, 9.0, 7.0}));
        alunos.add(new Aluno("Luiz Fernando", new double[]{6.5, 7.0, 8.5, 9.0}));
        alunos.add(new Aluno("Maria Clara", new double[]{9.0, 9.5, 10.0, 8.5}));
    }

    public List<Aluno> getAllAlunos() {
        return alunos;
    }

    public Optional<Aluno> getAlunoById(String id) {
        return alunos.stream().filter(aluno -> aluno.getId().equals(id)).findFirst();
    }

    public Aluno createAluno(Aluno aluno) {
        alunos.add(aluno);
        return aluno;
    }

    public Optional<Aluno> updateAluno(String id, Aluno alunoDetails) {
        Optional<Aluno> optionalAluno = getAlunoById(id);
        if (optionalAluno.isPresent()) {
            Aluno aluno = optionalAluno.get();
            aluno.setNotas(alunoDetails.getNotas());
        }
        return optionalAluno;
    }

    public boolean deleteAluno(String id) {
        return alunos.removeIf(aluno -> aluno.getId().equals(id));
    }
}
