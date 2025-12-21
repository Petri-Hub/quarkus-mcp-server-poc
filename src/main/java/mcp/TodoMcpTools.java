package mcp;

import java.util.UUID;

import dtos.CreateTodoDTO;
import dtos.UpdateTodoDTO;
import entities.Todo;
import io.quarkiverse.mcp.server.Tool;
import io.quarkiverse.mcp.server.ToolResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import services.TodoService;

@ApplicationScoped
public class TodoMcpTools {
  
  @Inject
  private TodoService service;

  @Transactional
  @Tool(
    name = "create-todo", 
    title = "Creates a todo task", 
    description = "Creates a todo task and saves it persistently", structuredContent = true)
  public Todo createTodo(@Valid CreateTodoDTO dto){
    return service.createTodo(dto);    
  }

  @Transactional
  @Tool(
    name = "update-todo", 
    title = "Updates a todo task", 
    description = "Updates a todo task and saves it persistently", structuredContent = true)
  public Todo updateTodo(@NotNull UUID id, @Valid UpdateTodoDTO dto){
    return service.updateTodo(id, dto);    
  }

  @Transactional
  @Tool(
    name = "delete-todo", 
    title = "Deletes a todo task", 
    description = "Deletes a todo task permanently")
  public ToolResponse deleteTodo(@NotNull UUID id){
    service.deleteTodo(id);
    
    return ToolResponse.success("Deleted.");
  }
}
