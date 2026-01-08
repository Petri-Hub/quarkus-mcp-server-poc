package dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTodoDTO {
  
  @NotBlank
  @Size(max = 255, min = 3)
  @Schema(description = "The task description", examples = "Buy milk", minLength = 3, maxLength = 255)
  private String task;
}