import java.util.Stack;

public class Stack2{
    public static void main(String[] args) {
        String sentence = "Department of Statistics and Computer Science";
        String[] words = sentence.split(" ");
        Stack<String> stack =new Stack<>();

        for (String word : words) {
            stack.push(word);
        }
        StringBuilder result = newBuilder();
        while (!stack.isEmpty()){
            result.append(stack.pop());
            if (!stack.isEmpty()) {
                result.append(" "); 
            }
        }
        System.out.println("Input : " + sentence);
        System.out.println("Output : " + result); 

    }
}
    


