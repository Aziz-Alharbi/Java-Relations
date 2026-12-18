package com.example.onetoone.Controller;

import com.example.onetoone.Api.ApiResponse;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping({"/api/v1/teachers", "/api/v1/customer"})
public class TeacherController {

    private final TeacherService customerService;


    @GetMapping("/getAll")
    public ResponseEntity<?> getAllCustomer(){
        return ResponseEntity.status(200).body(customerService.getAllTeacher());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCustomer(@Valid @RequestBody Teacher customer){
        customerService.addTeacher(customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer has been added successfully !"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Integer id, @RequestBody @Valid Teacher customer){
        customerService.updateTeacher(id, customer);
        return ResponseEntity.status(200).body("Customer is updated successfully !");

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Integer id) {
        customerService.deleteTeacher(id);
        return ResponseEntity.status(200).body("Customer is deleted successfully !");
    }



}
