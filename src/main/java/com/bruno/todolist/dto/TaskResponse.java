package com.bruno.todolist.dto;

import com.bruno.todolist.entity.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDateTime;

public record TaskResponse(
     Long id,
     String titulo,
     String descricao,
     @Enumerated(EnumType.STRING)
     Status status,
     LocalDateTime dataCriacao,
     LocalDateTime dataAtualizacao){
}
