package constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class McpTools {
  public static final String CREATE_TODO = "create-todo";
  public static final String UPDATE_TODO = "update-todo";
  public static final String DELETE_TODO = "delete-todo";
}