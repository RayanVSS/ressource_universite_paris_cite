package firstorder;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class FirstOrder {

  private FirstOrder() {}


  public sealed interface Formula {
    Set<String> freeVariables();

    boolean eval(Interpretation interpretation, Map<String, Integer> state);

    default Formula or(Formula other) {
      return FirstOrder.or(this, other);
    }

    default Formula and(Formula other) {
      return FirstOrder.and(this, other);
    }
  }

  public enum Constant implements Formula {
    TRUE,
    FALSE;

    @Override
    public Set<String> freeVariables() {
      return Set.of();
    }

    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      return switch (this) {
        case TRUE -> true;
        case FALSE -> false;
      };
    }

    @Override
    public String toString() {
      return switch (this) {
        case TRUE -> "⊤";
        case FALSE -> "⊥";
      };
    }
  }

  public record Atom(String predicate, String variable) implements Formula {
    @Override
    public Set<String> freeVariables() {
      return Set.of(variable);
    }

    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      return interpretation
        .predicates()
        .get(predicate)
        .contains(Objects.requireNonNullElseGet(state.get(variable), () -> { throw new UnassignedVariableException(variable); }));
    }

    @Override
    public final String toString() {
      return String.format("%s(%s)", predicate, variable);
    }
  }

  public record Not(Formula subformula) implements Formula {
    @Override
    public Set<String> freeVariables() {
      return subformula.freeVariables();
    }

    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      return !subformula.eval(interpretation, state);
    }

    @Override
    public final String toString() {
      return String.format("¬%s", subformula);
    }
  }

  private sealed interface BinOp extends Formula {
    Formula left();
    Formula right();

    @Override
    default Set<String> freeVariables() {
      var result = new HashSet<String>();
      result.addAll(left().freeVariables());
      result.addAll(right().freeVariables());
      return result;
    }
  }

  public record And(Formula left, Formula right) implements BinOp {
    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      return (
        left.eval(interpretation, state) && right.eval(interpretation, state)
      );
    }

    @Override
    public final String toString() {
      return String.format("(%s ∧ %s)", left, right);
    }
  }

  public record Or(Formula left, Formula right) implements BinOp {
    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      return (
        left.eval(interpretation, state) || right.eval(interpretation, state)
      );
    }
    @Override
    public final String toString() {
      return String.format("(%s ∨ %s)", left, right);
    }
  }

  private sealed interface Quantifier extends Formula {
    String variable();
    Formula subformula();

    @Override
    default Set<String> freeVariables() {
      var result = new HashSet<String>(subformula().freeVariables());
      result.remove(variable());
      return result;
    }
  }

  private record ForAll(String variable, Formula subformula)
    implements Quantifier {
    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      var stateCopy = new HashMap<>(state);
      for (int val : interpretation.domain()) {
        stateCopy.put(variable, val);
        if (!subformula.eval(interpretation, stateCopy)) return false;
      }
      return true;
    }

    @Override
    public final String toString() {
      return String.format("∀%s.%s", variable, subformula);
    }
  }

  private record Exists(String variable, Formula subformula)
    implements Quantifier {
    @Override
    public boolean eval(
      Interpretation interpretation,
      Map<String, Integer> state
    ) {
      var stateCopy = new HashMap<>(state);
      for (int val : interpretation.domain()) {
        stateCopy.put(variable, val);
        if (subformula.eval(interpretation, stateCopy)) return true;
      }
      return false;
    }

    @Override
    public final String toString() {
      return String.format("∃%s.%s", variable, subformula);
    }
  }

  public static Formula TRUE = Constant.TRUE;

  public static Formula FALSE = Constant.FALSE;

  public static Formula atom(String predicate, String variable) {
    return new Atom(predicate, variable);
  }

  public static Formula not(Formula formula) {
    return new Not(formula);
  }

  public static Formula and(Formula left, Formula right) {
    return new And(left, right);
  }

  public static Formula or(Formula left, Formula right) {
    return new Or(left, right);
  }

  public static Formula forAll(String variable, Formula formula) {
    return new ForAll(variable, formula);
  }

  public static Formula exists(String variable, Formula formula) {
    return new Exists(variable, formula);
  }

  public record Interpretation(
    Set<Integer> domain,
    Map<String, Set<Integer>> predicates
  ) {
    public boolean eval(Formula f) {
      return f.eval(this, Map.of());
    }

    public boolean eval(Map<String, Integer> state, Formula f) {
      return f.eval(this, state);
    }
  }

  public static Interpretation interpretation(
    Set<Integer> domain,
    Map<String, Set<Integer>> predicates
  ) {
    return new Interpretation(domain, predicates);
  }
}
