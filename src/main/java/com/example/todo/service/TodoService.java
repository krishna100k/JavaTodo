package com.example.todo.service;
import java.util.List;

import com.example.todo.dto.CreateTodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    public List<TodoResponse> getAllTodos(){
        return todoRepository.findAll()
                .stream()
                .map(todo -> new TodoResponse(todo.getId(), todo.getTitle(), todo.isCompleted()))
                .toList();
    }

    public void AddTodo(CreateTodoRequest request){
        Todo newTodo = new Todo();
        newTodo.setTitle(request.title());
        newTodo.setCompleted(false);

        todoRepository.save(newTodo);
    }

}
