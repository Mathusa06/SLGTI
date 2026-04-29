import java.util.Stack;

public class Stack1 {
    public static void main(String[]args){
        String input = "abcde";
        Stack<Character> stack = new Stack<>();

        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        System.out.println("Input : " + input);
        System.out.println("outut : " + reversed);
    }
}