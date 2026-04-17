package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping({"/","/"})
public class TaskController {
    @GetMapping({"/","/task"})
    public String task(Model model){
        List<TaskItem> listTask = new ArrayList<>();
        listTask.add(new TaskItem("id101","Làm bài tập ","1/1/2026","LOW"));
        return "task-form";
    }


    @PostMapping("/task")
    public String doTask( Model model){

    }


    }
    @GetMapping({"/","/list"})
    public String list(Model model){
        return "task-list";
    }

