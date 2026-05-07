package acc.br.student.controller;

import acc.br.student.Service.AlunoService;
import acc.br.student.entity.Aluno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AlunoController
{
    @Autowired
    AlunoService alunoService;

    @GetMapping("/aluno")
    private List<Aluno> getAllStudent()
    {
        return alunoService.getAllStudent();
    }

    @GetMapping("/aluno/{id}")
    private Aluno getStudent(@PathVariable("id") int id)
    {
        return alunoService.getStudentById(id);
    }

    @DeleteMapping("/aluno/{id}")
    private void deleteStudent(@PathVariable("id") int id)
    {
        alunoService.delete(id);
    }

    @PostMapping("/aluno")
    private int saveStudent(@RequestBody Aluno aluno)
    {
        alunoService.saveOrUpdate(aluno);
        return aluno.getId();
    }
    @PutMapping("/aluno/update")
    private int updateStudent(@RequestBody Aluno aluno)
    {
        alunoService.saveOrUpdate(aluno);
        return aluno.getId();
    }
}