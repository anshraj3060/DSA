import java.util.Stack;

public class Q6 {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> stack1 = new Stack<>();
        Stack<Character> stack2 = new Stack<>();
        for(int i = 0;i<s.length();i++){
            char ch1 = s.charAt(i);
            if(ch1 != '#'){
                stack1.push(ch1);
            }else if(!stack1.isEmpty()){
                stack1.pop();
            }
        }
        for(int i = 0;i<t.length();i++){
            char ch2 = t.charAt(i);
            if(ch2 != '#'){
                stack2.push(ch2);
            }else if(!stack2.isEmpty()){
                stack2.pop();
            }
        }
        return stack1.equals(stack2); //compare for stack

        /*StringBuilder sb1 = new StringBuilder("");
        StringBuilder sb2 = new StringBuilder("");
        while(!stack1.isEmpty()){
            sb1.append(stack1.pop());
        }
        while(!stack2.isEmpty()){
            sb2.append(stack2.pop());
        }
        return sb1.compareTo(sb2)==0; */
    }
    public static void main(String[] args) {
        Q6 obj = new Q6();
        System.out.println(obj.backspaceCompare("ab#c", "ad#c"));
        System.out.println(obj.backspaceCompare("ab##", "c#d#"));
        System.out.println(obj.backspaceCompare("a#c", "b"));
    }
}
//jgiy

