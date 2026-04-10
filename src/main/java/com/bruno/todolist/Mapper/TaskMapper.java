package com.bruno.todolist.Mapper;

import com.bruno.todolist.dto.TaskRequest;
import com.bruno.todolist.dto.TaskResponse;
import com.bruno.todolist.entity.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    TaskResponse toDto(Task task);
    Task toEntity(TaskRequest dto);
}
