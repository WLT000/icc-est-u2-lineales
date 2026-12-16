package stacks.demos;
import java.util.ArrayDeque;
import java.util.Deque;


public class StackDemo2 {
    public String run(String text){
        String clean = text.strip();
        if (clean.isEmpty()){
            return "";
        }
        Deque<String> stack = new ArrayDeque<>();
        for(String pal : clean.split("\\s+")){
            stack.push(pal);
        }
        StringBuilder result = new StringBuilder();
        while ((!stack.isEmpty())) {
            if(result.length() > 0 ){
                result.append(" ");
            }
            result.append(stack.pop());
        }
        return result.toString();

    }
}
