package com.example.studentsystem.Controller;

import com.example.studentsystem.ApiResponse.ApiResponse;
import com.example.studentsystem.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student s){
        students.add(s);
        return new ApiResponse("Student successfully added");
    }

    @GetMapping("/get")
    public ArrayList<Student> getStudents(){
        return students;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateStudent(@PathVariable String id,@RequestBody Student s){
        for(int i =0;i< students.size();i++){
            if(students.get(i).getId().equals(id)){
                s.setId(id);
                students.set(i,s);
                return new ApiResponse("Student successfully updated");
            }
        }
        return new ApiResponse("Student not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteStudent(@PathVariable String id){
        for(int i =0;i< students.size();i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return new ApiResponse("Student successfully deleted");
            }
        }
        return new ApiResponse("Student not found");
    }

    @GetMapping("/classify")
    public ArrayList<String> classifyStudents(){
        ArrayList<String> result = new ArrayList<>();

        for(Student s : students){
            double gpa = s.getGpa();
            String category;

            if(gpa >= 4.5){
                category = "Excellent (Honors)";
            } else if(gpa >= 4.0){
                category = "Very Good";
            } else if(gpa >= 3.0){
                category = "Good";
            } else {
                category = "Pass";
            }

            result.add(s.getName() + " -> " + category);
        }

        return result;
    }

    @GetMapping("/above-average")
    public ArrayList<Student> aboveAverageStudents(){
        double sum = 0;

        for(Student s : students){
            sum += s.getGpa();
        }

        double avg = sum / students.size();
        ArrayList<Student> result = new ArrayList<>();

        for(Student s : students){
            if(s.getGpa() > avg){
                result.add(s);
            }
        }

        return result;
    }
}
