package stacks.demos;
import java.util.Stack;

public class StackDemo2 {
    public String run(String text){
        String clean = text.strip();
        if (clean.isEmpty()){
            return "";
        }
        Stack<String> stack = new Stack<>();
        for(String pal : clean.split("\\s + ")){
            stack.push(pal);
        }
        StringBuilder result = new StringBuilder();
        while ((!stack.isEmpty())) {
            if(result.length() > 0 ){
                result.append(" ");
                result.append(stack.pop());
            }
        }
        return result.toString();

    }
}
