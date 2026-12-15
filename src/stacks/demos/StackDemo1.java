package stacks.demos;
import java.util.Stack;

public class StackDemo1 {
    public boolean run(){
        Stack<Character> stack = new Stack<>();
        String open = "([{";
        String close = ")]}";
        String text = "{()+()}";
        for (char ch : text.toCharArray()) {
            if(open.indexOf(ch) > 0){
                stack.push(ch);
            }else if (close.indexOf(ch) >= 0){
                int kind = close.indexOf(ch);
                if (stack.isEmpty() || stack.pop()!=open.charAt(kind)){
                    return false;
                }
            }
        }
        return stack.isEmpty();

    }
}
