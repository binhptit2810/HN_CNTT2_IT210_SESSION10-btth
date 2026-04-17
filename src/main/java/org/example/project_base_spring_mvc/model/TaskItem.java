package org.example.project_base_spring_mvc.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItem {
    @NotNull(message = "Id không được để trống")
    private String id;
    @NotNull(message = "title không được để trống")
    private String title;
    @DateTimeFormat
    @NotBlank(message = "dealine phải là ngày tương lai ở thời điểm hiện tại")
    private LocalDate deadine;
    @NotNull(message = "chỉ được nhận HIGH MEDIUM hoặc LOW")
    private String priority;
    public TaskItem(){

    }
    public TaskItem(String id,String title,LocalDate deadine,String priority){
        this.id= id;
        this.title =title;
        this.deadine =deadine;
        this.priority =priority;
    }
    // phương thức getter setter
    public String getId(String id){
        return id;
    }
    public String getTitle(String title){
        return title;
    }
    public LocalDate getDeadine(LocalDate deadine){
        return deadine;
    }
    public String getPriority(String priority){
        return priority;
    }
    public void setId(String id){
        this.id =id;
    }
    public void setTitle(String title){
        this.title =title;
    }
    public void setDeadine(LocalDate deadine){
        this.deadine = deadine;
    }
    public void setPriority(String priority){
        this.priority =priority;
    }


}
