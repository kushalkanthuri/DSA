import java.util.ArrayList;

class Implementation1 {
    static class Stack {
        static ArrayList<Integer> lst = new ArrayList<>();

        // isEmpty
        public static boolean isEmpty() {
            return lst.size() == 0;
        }

        // push
        public static void push(int data) {
            lst.add(data);
        }

        // pop
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = lst.get(lst.size() - 1);
            lst.remove(lst.size() - 1);
            return top;
        }

        // peek
        public static int peek() {
            if (isEmpty()) {
                return -1;
            }
            return lst.get(lst.size() - 1);
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }

    }
}