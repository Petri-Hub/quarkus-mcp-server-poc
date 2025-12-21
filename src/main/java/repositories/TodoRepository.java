package repositories;

import java.util.UUID;

import entities.Todo;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

public class TodoRepository implements PanacheRepositoryBase<Todo, UUID> {}