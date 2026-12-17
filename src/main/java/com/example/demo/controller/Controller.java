package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students/")
public class Controller {

    private Map<Integer, Student> student=new HashMap();
    @GetMapping("all")
    public List<Student> getAll(){
        return new ArrayList<>(student.values());
    }
    @PostMapping
    public String insertStudent(@RequestBody Student s){
        student.put(s.getId(),s);
        return "inserted";
    }

    @GetMapping("id/{id}")
    public Student getById(@PathVariable int id){
        return student.get(id);
    }

    @DeleteMapping("id/{id}")
    public String deleteById(@PathVariable int id){
        student.remove(id);
        return "deleted";
    }
    @PutMapping("id/{id}")
    public String updateById(@PathVariable int id,@RequestBody Student s){
        student.put(id,s);
        return "updated";
    }
}
