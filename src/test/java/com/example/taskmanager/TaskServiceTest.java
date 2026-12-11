package com.example.taskmanager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository repo;

    @InjectMocks
    TaskService service;

    @Test
    void allReturnsTasks() {
        when(repo.findAll()).thenReturn(
            List.of(new Task("Study", "TODO"))
        );

        List<Task> result = service.all();

        assertEquals(1, result.size());
        assertEquals("Study", result.get(0).getTitle());
        verify(repo).findAll();
    }

    @Test
    void getReturnsTask() {
        Task task = new Task("Study", "TODO");
        task.setId(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(task));

        Task result = service.get(1L);

        assertEquals("Study", result.getTitle());
    }

    @Test
    void getThrowsExceptionWhenTaskNotFound() {
        when(repo.findById(999L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class,
            () -> service.get(999L));
    }

    @Test
    void createSavesTask() {
        Task task = new Task("Study", "TODO");
        when(repo.save(task)).thenReturn(task);

        Task result = service.create(task);

        assertNotNull(result);
        verify(repo).save(task);
    }

    @Test
    void deleteRemovesTask() {
        Task task = new Task("Study", "TODO");
        task.setId(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(task));

        service.delete(1L);

        verify(repo).delete(task);
    }
}
