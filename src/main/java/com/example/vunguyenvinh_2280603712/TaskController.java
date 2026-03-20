package com.example.vunguyenvinh_2280603712;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/tasks")
    @ResponseBody
    public String addTask(@RequestParam String name) {
        Task task = new Task(name);
        taskRepository.save(task);
        return "Success";
    }
}
