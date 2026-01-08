package entities;

import java.util.UUID;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder.Default;

@Data
@Builder
@Entity
@Table(name = "todos")
@NoArgsConstructor
@AllArgsConstructor
public class Todo {

  @Id
  @Column(name = "id")
  @Default
  @Schema(description = "The unique ID of the todo", examples = "123e4567-e89b-12d3-a456-426614174000")
  private UUID id = UUID.randomUUID();

  @Column(name = "task")
  @Default
  @Schema(description = "The task description", examples = "Buy milk")
  private String task = "";

}