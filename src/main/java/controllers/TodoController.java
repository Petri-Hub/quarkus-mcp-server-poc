package controllers;

import java.util.List;
import java.util.UUID;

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
public class TodoController {
  
  @Inject
  private TodoService service;

  @GET
  public Response getTodos(){
    List<Todo> todos = service.getTodos();

    return Response
      .ok(todos)
      .build();
  }

  @GET
  @Path("/{id}")
  public Response getTodoById(@PathParam("id") UUID id){
    Todo todo = service.getTodoById(id);

    return Response
      .ok(todo)
      .build();
  }

  @POST
  @Transactional
  public Response createTodo(@Valid CreateTodoDTO dto){
    Todo todo = service.createTodo(dto);

    return Response
      .ok(todo)
      .build();
  }

  @PATCH
  @Path("/{id}")
  @Transactional
  public Response updateTodo(@PathParam("id") UUID id, UpdateTodoDTO dto){
    Todo todo = service.updateTodo(id, dto);

    return Response
      .ok(todo)
      .build();
  }

  @DELETE
  @Path("/{id}")
  @Transactional
  public Response deleteTodo(@PathParam("id") UUID id){
    service.deleteTodo(id);

    return Response
      .noContent()
      .build();
  }
}