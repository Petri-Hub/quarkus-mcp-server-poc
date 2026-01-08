package services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositories.TodoRepository;

import java.util.List;
import java.util.UUID;

import dtos.CreateTodoDTO;
import dtos.UpdateTodoDTO;
import entities.Todo;
import exceptions.TodoNotFoundException;

@ApplicationScoped
public class TodoService {
  
  @Inject
  private TodoRepository repository;

  public List<Todo> getTodos(){
    return repository.listAll();
  }

  public Todo getTodoById(UUID id){
    return repository
      .findByIdOptional(id)
      .orElseThrow(TodoNotFoundException::new);
  }

  public Todo createTodo(CreateTodoDTO dto){
    Todo todo = Todo.builder()
      .task(dto.getTask())
      .build();

    repository.persist(todo);

    return todo;
  }

  public Todo updateTodo(UUID id, UpdateTodoDTO dto){
    Todo todo = repository
      .findByIdOptional(id)
      .orElseThrow(TodoNotFoundException::new);

    if(dto.getTask() != null){
      todo.setTask(dto.getTask());
    }

    repository.persist(todo);

    return todo;
  }

  public void deleteTodo(UUID id){
    Todo todo = repository
      .findByIdOptional(id)
      .orElseThrow(() -> new RuntimeException("Todo not found"));

      repository.delete(todo);
  }
}
