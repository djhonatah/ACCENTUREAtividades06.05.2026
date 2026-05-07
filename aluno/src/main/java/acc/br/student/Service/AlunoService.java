package acc.br.student.Service;


import acc.br.student.entity.Aluno;
import acc.br.student.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class AlunoService {
        @Autowired

        AlunoRepository alunoRepository;

        public List<Aluno> getAllStudent() {
            List<Aluno> alunos = new ArrayList<Aluno>();
            alunoRepository.findAll().forEach(aluno -> alunos.add(aluno));
            return alunos;
        }


        public Aluno getStudentById(int id) {
            return alunoRepository.findById(id).get();
        }

        public Aluno saveOrUpdate(Aluno aluno) {
            alunoRepository.save(aluno);
            return aluno;
        }

        public void delete(int id) {
            alunoRepository.deleteById(id);
        }
}