package acc.br.GenAi.repository;

import acc.br.GenAi.model.InputOutput;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InputOutputRepository extends JpaRepository<InputOutput, Long> {
}