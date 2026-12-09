
package com.example.taskmanager;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "https://hoppscotch.io")
@RestController
@RequestMapping("/api")
public class TaskController {

    private final List<Task> tasks = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    @GetMapping("/hello")
    public String hello() {
        return "Hello API";
    }

    // GET: View all tasks
    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return tasks;
    }

    // GET: View task by ID
    @GetMapping("/tasks/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a task
    @PostMapping("/tasks")
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        task.setId(counter.getAndIncrement());

        if (task.getStatus() == null) {
            task.setStatus("TODO");
        }

        tasks.add(task);

        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    // PUT: Update a task
    @PutMapping("/tasks/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @RequestBody Task updatedTask) {

        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setTitle(updatedTask.getTitle());
                task.setStatus(updatedTask.getStatus());
                return ResponseEntity.ok(task);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE: Delete a task
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        boolean removed = tasks.removeIf(task -> task.getId().equals(id));

        if (removed) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
