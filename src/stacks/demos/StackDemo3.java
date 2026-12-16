package stacks.demos;
import java.util.ArrayDeque;
import java.util.Deque;


public class StackDemo3 {
    public int run(String expression){
    if (expression.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        
        Deque<Integer> stack = new ArrayDeque<>();
        for (String operador : expression.strip().split("\\s+")) {
            if (!operador.equals("+") && !operador.equals("-")
                    && !operador.equals("*") && !operador.equals("/")) {
                stack.push(Integer.parseInt(operador));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }
            int derecha = stack.pop();
            int izquierda = stack.pop();
            int result;
            switch (operador) {
                case "+": result = izquierda + derecha; break;
                case "-": result = izquierda - derecha; break;
                case "*": result = izquierda * derecha; break;
                default:
                    if (derecha == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    result = izquierda / derecha;
            }
            stack.push(result);
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        return stack.pop();
    }
    
}
