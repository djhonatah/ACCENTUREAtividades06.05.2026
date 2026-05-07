package acc.br.student.repository;


import acc.br.student.entity.Aluno;
import org.springframework.data.repository.CrudRepository;


public interface AlunoRepository extends CrudRepository<Aluno, Integer> {

}

