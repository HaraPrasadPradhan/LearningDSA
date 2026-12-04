import java.util.*;

public class Stack_Taking_Input {
    class Stack {
        ArrayList<Integer> list = new ArrayList<>();
        public boolean isEmpty() {
            if(list.size() == 0) {
                return true;
            }
            return false;
        }


        // Push Operation
        public void push(int data) {
            list.add(data);
        }

        // Pop Operation
        public int pop() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            System.out.println("Popped Element: " + list.get(list.size() - 1));
            list.remove(list.size() - 1);
            return list.get(list.size() - 1);
        }
        // Peek Operation
        public int peek() {
            if(isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            System.out.println("Top: " + list.get(list.size() - 1));
            return list.get(list.size() - 1);
        }
    }
    public static void main(String args[]) {
        Stack_Taking_Input stackList = new Stack_Taking_Input();
        Stack stack = stackList.new Stack();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the capacity of the stack: ");
        int capacity = sc.nextInt();
        for(int i = 0; i < capacity; i++) {
            System.out.println("Enter the element to push: ");
            int value = sc.nextInt();
            stack.push(value);
        }
        stack.peek();
        stack.pop();
        stack.peek();
        sc.close();
    }
}
