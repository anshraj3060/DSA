import java.util.Stack;

public class Q3 {
    public boolean isValid(String s) {
        Stack<Character> stack1 = new Stack<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch==')' || ch=='}' || ch==']'){
                if(stack1.isEmpty()){
                    return false;
                }
            }
            if(ch=='(' || ch=='{' || ch=='['){
                stack1.push(ch);
            }else if(ch==')'){
                if(stack1.peek()=='('){
                    stack1.pop();
                }else{
                    return false;
                }
            }else if(ch=='}'){
                if(stack1.peek()=='{'){
                    stack1.pop();
                }else{
                    return false;
                }
            }else {
                if(stack1.peek()=='['){
                    stack1.pop();
                }else{
                    return false;
                }
            }
        }
        if(stack1.isEmpty()){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Q3 obj = new Q3();
        System.out.println(obj.isValid("()"));
        System.out.println(obj.isValid("()[]{}"));
        System.out.println(obj.isValid("([])"));
        System.out.println(obj.isValid("([)]"));
    }
}
