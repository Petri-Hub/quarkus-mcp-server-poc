package mcp;

import java.util.List;
import java.util.UUID;

import entities.Todo;
import io.quarkiverse.mcp.server.CompleteResourceTemplate;
import io.quarkiverse.mcp.server.Resource;
import io.quarkiverse.mcp.server.ResourceTemplate;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.MediaType;
import services.TodoService;

@ApplicationScoped
public class TodosMcpResources {
  
  @Inject
  private TodoService service;

  @Resource(
    name = "get-todos", 
    uri = "poc:///todos",
    title = "Get all todos",
    description = "Returns all todos registered from an user",
    mimeType = MediaType.APPLICATION_JSON)
  public List<Todo> getTodos(){
    return service.getTodos();
  } 

  @ResourceTemplate(
    name = "get-todo-by-id",
    uriTemplate = "poc:///todos/{id}",
    title = "Get a todo by ID",
    description = "Gets a todo searching by its id",
    mimeType = MediaType.APPLICATION_JSON)
  public Todo getTodoById(String id){
    return service.getTodoById(UUID.fromString(id));
  }

  @CompleteResourceTemplate(value = "get-todo-by-id")
  public List<String> autocompleteGetTodoById(String id){
    return service.getTodos().stream()
      .map(Todo::getId)
      .map(UUID::toString)
      .filter(todoId -> id == null || id.isBlank() || todoId.contains(id))
      .toList();
  }
}
