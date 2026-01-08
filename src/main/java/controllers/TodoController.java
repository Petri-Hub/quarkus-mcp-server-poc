package controllers;

import java.util.List;
import java.util.UUID;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import dtos.CreateTodoDTO;
import dtos.UpdateTodoDTO;
import entities.Todo;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import services.TodoService;

@Path("/todos")
@Tag(name = "Todo Controller", description = "Operations related to Todos")
public class TodoController {
  
  @Inject
  private TodoService service;

  @GET
  @Operation(summary = "Get all todos", description = "Returns a list of all todos in the database")
  @APIResponse(responseCode = "200", description = "List of todos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Todo.class, type = SchemaType.ARRAY)))
  public Response getTodos(){
    List<Todo> todos = service.getTodos();

    return Response
      .ok(todos)
      .build();
  }

  @GET
  @Path("/{id}")
  @Operation(summary = "Get todo by ID", description = "Returns a single todo by its unique ID")
  @APIResponse(responseCode = "200", description = "The found todo", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Todo.class)))
  @APIResponse(responseCode = "404", description = "Todo not found")
  public Response getTodoById(@Parameter(description = "The ID of the todo to retrieve", required = true) @PathParam("id") UUID id){
    Todo todo = service.getTodoById(id);

    return Response
      .ok(todo)
      .build();
  }

  @POST
  @Transactional
  @Operation(summary = "Create a new todo", description = "Creates a new todo with the provided task description")
  @APIResponse(responseCode = "200", description = "The created todo", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Todo.class)))
  public Response createTodo(@Valid CreateTodoDTO dto){
    Todo todo = service.createTodo(dto);

    return Response
      .ok(todo)
      .build();
  }

  @PATCH
  @Path("/{id}")
  @Transactional
  @Operation(summary = "Update an existing todo", description = "Updates the task description of an existing todo")
  @APIResponse(responseCode = "200", description = "The updated todo", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Todo.class)))
  @APIResponse(responseCode = "404", description = "Todo not found")
  public Response updateTodo(@Parameter(description = "The ID of the todo to update", required = true) @PathParam("id") UUID id, UpdateTodoDTO dto){
    Todo todo = service.updateTodo(id, dto);

    return Response
      .ok(todo)
      .build();
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  @Operation(summary = "Delete a todo", description = "Deletes an existing todo by its ID")
  @APIResponse(responseCode = "204", description = "Todo deleted successfully")
  @APIResponse(responseCode = "404", description = "Todo not found")
  public Response deleteTodo(@Parameter(description = "The ID of the todo to delete", required = true) @PathParam("id") UUID id){
    service.deleteTodo(id);

    return Response
      .noContent()
      .build();
  }
}