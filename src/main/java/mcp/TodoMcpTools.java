package mcp;

import java.util.UUID;

import constants.McpTools;
import dtos.CreateTodoDTO;
import dtos.UpdateTodoDTO;
import exceptions.TodoNotFoundException;
import io.quarkiverse.mcp.server.Elicitation;
import io.quarkiverse.mcp.server.ElicitationResponse;
import io.quarkiverse.mcp.server.Tool;
import io.quarkiverse.mcp.server.ToolResponse;
import io.quarkiverse.mcp.server.WrapBusinessError;
import io.quarkiverse.mcp.server.ElicitationRequest.BooleanSchema;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.extern.jbosslog.JBossLog;
import services.TodoService;

@JBossLog
@ApplicationScoped
public class TodoMcpTools {
  
  @Inject
  private TodoService service;

  @Transactional
  @Tool(
    name = McpTools.CREATE_TODO, 
    title = "Creates a todo task", 
    description = "Creates a todo task and saves it persistently", 
    structuredContent = true)
  public ToolResponse createTodo(@Valid CreateTodoDTO dto){
    return ToolResponse.structuredSuccess(service.createTodo(dto));    
  }

  @Transactional
  @Tool(
    name = McpTools.UPDATE_TODO, 
    title = "Updates a todo task", 
    description = "Updates a todo task and saves it persistently", 
    structuredContent = true)
  @WrapBusinessError(value = TodoNotFoundException.class)
  public ToolResponse updateTodo(@NotNull String id, @Valid UpdateTodoDTO dto){
    return ToolResponse.structuredSuccess(service.updateTodo(UUID.fromString(id), dto));    
  }

  @Transactional
  @Tool(
    name = McpTools.DELETE_TODO, 
    title = "Deletes a todo task", 
    description = "Deletes a todo task permanently")
  public ToolResponse deleteTodo(@NotBlank String id, Elicitation elicitation){
    if(elicitation.isSupported()){
      ElicitationResponse response = elicitation.requestBuilder()
        .setMessage("Continue? This action will permanently delete a todo.")
        .addSchemaProperty("accepted", new BooleanSchema())
        .build()
        .sendAndAwait();
        
      boolean acceptedElicitation = response.actionAccepted();
      boolean acceptedDeletion = Boolean.TRUE.equals(response.content().getBoolean("accepted"));

      if(!acceptedElicitation || !acceptedDeletion){
        return ToolResponse.error("User rejected deletion confirmation.");
      }
    }

    service.deleteTodo(UUID.fromString(id));
    
    return ToolResponse.success("Deleted.");
  }
}
