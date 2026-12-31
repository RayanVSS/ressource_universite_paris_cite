package firstorder;

public class UnassignedVariableException extends RuntimeException {

  private String variable;

  public UnassignedVariableException(String variable) {
    this.variable = variable;
  }

  @Override
  public String getMessage() {
    return String.format("%s is unassigned.", variable);
  }
}
