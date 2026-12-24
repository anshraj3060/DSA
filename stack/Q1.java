
public class Q1 {

    static class Stack {

        static int[] arr = new int[5];
        static int top = -1;

        public static void push(int data) {
            if (top == arr.length - 1) {
                System.out.println("Stack overflow!array is full");
                return;
            }
            top++;
            arr[top] = data;
        }

        public static int pop() {
            if (top == -1) {
                System.out.println("array is empty");
                return -1;
            }
            int temp = arr[top];
            top--;
            return top;
        }

        public static int peek() {
            if (top == -1) {
                System.out.println("array is empty");
                return -1;
            }
            return arr[top];
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(4);
        s.push(5);
        s.push(9);
        s.push(0);
        // Stack.push(2);

        while(top != -1)
        {
            System.out.println(s.peek());
            s.pop();
        }
    }
}
