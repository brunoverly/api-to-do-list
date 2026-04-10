package com.bruno.todolist.Mapper;

import com.bruno.todolist.dto.TaksRequest;
import com.bruno.todolist.dto.TaskResponse;
import com.bruno.todolist.entity.Task;
import org.mapstruct.Mapper;

@Mapper
public interface TaskMapper {
    TaskResponse toDto(Task task);
    Task toEntity(TaksRequest task);
}
