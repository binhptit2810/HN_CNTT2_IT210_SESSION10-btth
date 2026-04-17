package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class TaskController {

    List<TaskItem> listTask = new ArrayList<>();

    @GetMapping({"/", "/task"})
    public String task(Model model){
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }

    @PostMapping("/task")
    public String doTask(@Valid @ModelAttribute("task") TaskItem task,
                         BindingResult result,
                         Model model){

        if(result.hasErrors()){
            return "task-form";
        }

        listTask.add(task);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String list(Model model){
        model.addAttribute("tasks", listTask);
        return "task-list";
    }
}