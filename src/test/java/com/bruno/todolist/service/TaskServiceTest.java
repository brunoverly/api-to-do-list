package com.bruno.todolist.service;

import com.bruno.todolist.Mapper.TaskMapper;
import com.bruno.todolist.Mapper.TaskMapper;
import com.bruno.todolist.Mapper.TaskMapperImpl;
import com.bruno.todolist.dto.TaskRequest;
import com.bruno.todolist.dto.TaskResponse;
import com.bruno.todolist.entity.Status;
import com.bruno.todolist.entity.Task;
import com.bruno.todolist.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @Spy
    private TaskMapper mapper = new TaskMapperImpl();

    @InjectMocks
    private TaskService service;

    @Test
    @DisplayName("Deve retornar uma task quando o ID for válido")
    void findByIdCase1() throws Exception {
        // Cria um objeto de teste
        Task task = new Task();
        task.setId(1L);
        task.setTitulo("Task teste");
        task.setDescricao("Task para teste com Junit e Mockito");
        task.setDataCriacao(LocalDateTime.now());

        // Simula o comportamento da repository.findById
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        // Chama o método que quer testar
        TaskResponse result = service.findById(1L);

        // Verifica se o resultado é como esperado
        assertEquals(task.getId(), result.id());
        assertEquals(task.getTitulo(), result.titulo());
        assertEquals(task.getDescricao(), result.descricao());
        assertEquals(task.getDataCriacao(), result.dataCriacao());
    }


    @Test
    @DisplayName("Deve lançar uma exception devido id não encontrado")
    void findByIdCase2() throws Exception {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.findById(99L));
    }
}