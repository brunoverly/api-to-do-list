package com.bruno.todolist.service;

import com.bruno.todolist.Mapper.TaskMapper;
import com.bruno.todolist.dto.TaskRequest;
import com.bruno.todolist.dto.TaskResponse;
import com.bruno.todolist.entity.Task;
import com.bruno.todolist.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class TaskService {

    @Autowired
    private TaskRepository repository;

    @Autowired
    private TaskMapper mapper;

    public Page<TaskResponse> findAll(Pageable pageable) {
        log.info("Buscando todos as tasks cadastradas");
        Page<Task> page = repository.findAll(pageable);
        return page.map(task -> mapper.toDto(task));
    }

    public TaskResponse save(TaskRequest dto) {
            var taskEntity = mapper.toEntity(dto);
            taskEntity.setDataCriacao(LocalDateTime.now());
            log.info("Salvando a task no banco");
            repository.save(taskEntity);
            var taskResponse = mapper.toDto(taskEntity);

            return taskResponse;
    }

    public TaskResponse findById(Long id) {
        log.info("Buscando a task no banco");

        var taskEntity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Task não localizada no banco"));

        return mapper.toDto(taskEntity);
    }

    public ResponseEntity<TaskResponse> update(TaskRequest dto, Long id) {
        log.info("Atualizando a task no banco");

        var existingTask = repository.findById(id).map(task ->  {
            if(dto.titulo() != null || !dto.titulo().isEmpty()) {
                task.setTitulo(dto.titulo());
            }
            if(dto.descricao() != null || !dto.descricao().isEmpty()) {
                task.setDescricao(dto.descricao());
            }
            if(dto.status() != null) {
                task.setStatus(dto.status());
            }
            task.setDataAtualizacao(LocalDateTime.now());
            return repository.save(task);
        }).orElseThrow(()-> new EntityNotFoundException("Task não localizada no banco"));

        return ResponseEntity.ok().body(mapper.toDto(existingTask));
    }

    public ResponseEntity<TaskResponse> delete(Long id) {
        log.info("Deletando a task no banco");
        var deletedTask = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Task não localizada no banco"));
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
