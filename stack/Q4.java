import java.util.Stack;

public class Q4 {
    public String removeDuplicates(String s) {
        Stack<Character> stack1 = new Stack<>();
        for(int i =s.length()-1; i>=0;i--){
            char ch = s.charAt(i);
            if(stack1.isEmpty()){
                stack1.push(ch);
            }else if(ch == stack1.peek()){
                stack1.pop();
            }else{
                stack1.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder("");
        while(!stack1.isEmpty()){
            sb.append(stack1.pop());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Q4 obj = new Q4();
        System.out.println(obj.removeDuplicates("abbaca"));
        System.out.println(obj.removeDuplicates("azxxzy"));
        System.out.println(obj.removeDuplicates("aaaaa"));
    }
}

