package com.example.taskmanager.service;

import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {


    private final Map<Long, Task> taskStore = new HashMap<>();
    private Long idCounter = 1L;

    @Override
    public Task createTask(Task task) {
        task.setId(idCounter++);
        taskStore.put(task.getId(), task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(taskStore.values());
    }

    @Override
    public Task getTaskById(Long id) {
        Task task = taskStore.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }
        return task;
    }

    @Override
    public Task updateTask(Long id, Task task) {
        Task existing = getTaskById(id);
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setCompleted(task.isCompleted());
        return existing;
    }

    @Override
    public void deleteTask(Long id) {
        if (!taskStore.containsKey(id)) {
            throw new TaskNotFoundException(id);
        }
        taskStore.remove(id);
    }

}
