package com.example.springBootCRUD.Service;

import com.example.springBootCRUD.Entity.Student;
import com.example.springBootCRUD.Repository.Student_Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final Student_Repository studentRepository;

    public StudentService(Student_Repository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student getStudent(Long id){
        Optional<Student> studentResp = studentRepository.findById(id);


        if(studentResp.isPresent()){
            return studentResp.get();
        }
        return null;
    }
    public List<Student> getAllStudent(){
       List<Student> studentList = studentRepository.findAll();
       return studentList;
    }

    public Student updateStudent(Long id,Student studentReq){
        Optional<Student> ExistingStudent = studentRepository.findById(id);
        if(ExistingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = ExistingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRoll_no(studentReq.getRoll_no());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setBranch(studentReq.getBranch());

        return studentRepository.save(studentToSave);
    }

    public boolean deleteStudent(Long id){
       Boolean isStudent = studentRepository.existsById(id);

       if(!isStudent){
           return false;
       }
        studentRepository.deleteById(id);
       return true;
    }
}

