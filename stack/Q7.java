import java.util.Stack;

public class Q7 {
    public String makeGood(String s) {
        Stack<Character> stack1 = new Stack<>();
        
        int i = 0;
        while(i<s.length()){
            char ch1 = s.charAt(i);
            
            if(!stack1.isEmpty() && ((ch1 >= 'a' && ch1 <= 'z' && stack1.peek() == (ch1-32)) || (ch1 >= 'A' && ch1 <= 'Z' && stack1.peek() == (ch1+32)))){
                stack1.pop();
                i++;
                  
            }else{
                stack1.push(ch1);
                i++;
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while(!stack1.isEmpty()){
            sb.append(stack1.pop());
        }
        return sb.reverse().toString();
    }
    public static void main(String[] args) {
        Q7 obj = new Q7();

        System.out.println(obj.makeGood("leEeetcode"));
        System.out.println(obj.makeGood("abBAcC"));
        System.out.println(obj.makeGood("s"));
    }
}

