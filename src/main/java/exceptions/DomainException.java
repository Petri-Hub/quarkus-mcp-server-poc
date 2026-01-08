package exceptions;

import lombok.Getter;

@Getter
public abstract class DomainException extends RuntimeException {
  private final String title;
  private final String code;

  protected DomainException(String message, String title, String code){
    super(message);
    this.title = title;
    this.code = code;
  }

  protected DomainException(String message, String title, String code, Throwable cause){
    super(message, cause);
    this.title = title;
    this.code = code;
  }

  @Override
  public String toString(){
    return "[%s] %s | %s".formatted(getCode(), getTitle(), getMessage());
  }
}
