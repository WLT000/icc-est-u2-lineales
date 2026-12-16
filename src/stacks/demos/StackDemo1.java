package stacks.demos;
import java.util.ArrayDeque;
import java.util.Deque;


public class StackDemo1 {
    public boolean run(){
        Deque<Character> stack = new ArrayDeque<>();
        String open = "([{";
        String close = ")]}";
        String text = "{()+()}";
        for (char ch : text.toCharArray()) {
            if(open.indexOf(ch) >= 0){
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
