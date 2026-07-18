package com.portfolio.taskmanager.service;
 
import com.portfolio.taskmanager.dto.TaskRequest;
import com.portfolio.taskmanager.model.Task;
import com.portfolio.taskmanager.model.User;
import com.portfolio.taskmanager.repository.TaskRepository;
import com.portfolio.taskmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
 
import java.util.List;
 
@Service
public class TaskService {
 
    @Autowired
    private TaskRepository taskRepository;
 
    @Autowired
    private UserRepository userRepository;
 
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
 
    public Task createTask(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority() != null ? request.getPriority() : "MEDIUM");
        task.setStatus(request.getStatus() != null ? request.getStatus() : "PENDING");
        task.setDueDate(request.getDueDate());
        task.setUser(getCurrentUser());
        return taskRepository.save(task);
    }
 
    public List<Task> getAllTasks() {
        return taskRepository.findByUser(getCurrentUser());
    }
 
    public List<Task> getTasksByStatus(String status) {
        return taskRepository.findByUserAndStatus(getCurrentUser(), status);
    }
 
    public List<Task> getTasksByPriority(String priority) {
        return taskRepository.findByUserAndPriority(getCurrentUser(), priority);
    }
 
    public Task updateTask(Long id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
 
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());
        task.setDueDate(request.getDueDate());
 
        return taskRepository.save(task);
    }
 
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}