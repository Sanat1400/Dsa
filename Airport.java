public class Airport {
    public static class stack {
        int[] arr = new int[100];
        int idx = -1;
        void push(int val) {
            if (idx == 99) {
                System.out.println("Stack is full  ");
                return;
            }
            idx++;
            arr[idx] = val;
        }

        int pop() {
            if (idx == -1) {
                System.out.println("Stack is empty");
                return -1;
            }
            int top = arr[idx];
            idx--;
            return top;
        }

        int size() {
            return idx + 1;
        }

        int peek() {
            if (idx == -1) {
                System.out.println("Stack is empty");
                return -1;
            }
            return arr[idx];
        }

        void display() {
            if (idx == -1) {
                System.out.println("Stack is empty");
                return;
            }
            for (int i = 0; i <= idx; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }

        boolean isempty() {
            return idx == -1;
        }
    }

    public static void main(String[] args) {
        stack st = new stack();  
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st.peek()); 
        System.out.println(st.pop());   
        st.display();
        System.out.println(st.isempty());
    }
}
