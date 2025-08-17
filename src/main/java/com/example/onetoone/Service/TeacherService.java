package com.example.onetoone.Service;


import com.example.onetoone.Api.ApiException;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public List<Teacher> getAllTeacher(){
       return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacher){
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, Teacher teacher){

        Teacher oldTeacher = teacherRepository.findTeacherById(id);
        if(oldTeacher == null){
            throw new ApiException("Teacher not found !");
        }
        oldTeacher.setName(teacher.getName());
        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){

        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher not found !");
        }
        teacherRepository.delete(teacher);

    }


}
