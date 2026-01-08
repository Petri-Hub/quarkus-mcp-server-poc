package exceptions;

public class TodoNotFoundException extends DomainException {
  public TodoNotFoundException(){
    super(
      "The todo was not found.",
      "Todo not found",
      "T001"
    );
  }

  public TodoNotFoundException(Throwable cause){
    super(
      "The todo was not found.",
      "Todo not found",
      "T001",
      cause
    );
  }
}
