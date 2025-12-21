package entities;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Entity
@Table(name = "todos")
public class Todo {

  @Id
  @Column(name = "id")
  private UUID id;

  @Column(name = "task")
  private String task;

}