package br.com.sistemacursos.repository;

import br.com.sistemacursos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    Optional<Aluno> findByEmailIgnoreCase(String email);
}
