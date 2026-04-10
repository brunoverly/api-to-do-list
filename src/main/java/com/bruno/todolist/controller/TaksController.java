package com.bruno.todolist.controller;

import com.bruno.todolist.dto.TaskRequest;
import com.bruno.todolist.dto.TaskResponse;
import com.bruno.todolist.service.TaskService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/task")
public class TaksController {

    @Autowired
    private TaskService service;



    @GetMapping
    public ResponseEntity<Page<TaskResponse>> findAll(@PageableDefault(size = 10, sort = "dataCriacao", direction = Sort.Direction.ASC) Pageable pageable, Sort sort) {
        log.info("Chamando o metodo de findAll no service");
        Page<TaskResponse> tasks = service.findAll(pageable);
        return ResponseEntity.ok(tasks);
    }


    @GetMapping("/{id}")
    public TaskResponse findById(@PathVariable Long id) {
        log.info("Chamando o metodo de findById no service");
        return service.findById(id);
    }



    @PostMapping
    public ResponseEntity<TaskResponse> save(@RequestBody @Valid TaskRequest dto) {
        log.info("Chamando o metodo de save no service");

        TaskResponse taskCreated = service.save(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(taskCreated.id())
                .toUri();

        return ResponseEntity.created(uri).body(taskCreated);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable Long id, @RequestBody @Valid TaskRequest dto) {
        log.info("Chamando o metodo de update no service");
        return service.update(dto, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TaskResponse> delete(@PathVariable Long id) {
        log.info("Chamando o metodo de delete no service");
        return service.delete(id);
    }
}
