import java.util.Stack;

public class Q2 {
    public static void pushBottom(char data, Stack<Character> s){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        char top = s.pop();
        pushBottom(data, s);
        s.push(top);
    }

    public static void reverse(Stack<Character> s){
        if(s.isEmpty()){
            return;
        }
        char top = s.pop();
        reverse(s);
        pushBottom(top, s);
    }
    public static void main(String[] args) {
        Stack<Character> s = new Stack<>();
        String temp = "Bosscoder";
        for(int i = temp.length()-1; i>=0;i--){
            s.push(temp.charAt(i));
        }
        reverse(s);

        while(!s.isEmpty()){
            System.out.print(s.peek());
            s.pop();
        }
    }
}
