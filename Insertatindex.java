import java.util.Stack;

public class Insertatindex {
    public static void main(String[] args) {
        Stack <Integer> st = new Stack<> ();
       st.push(23);
       st.push(45);
       st.push(46);
       st.push(89);
       st.push(67);
       int idx = 3;
       int x = 8;
       Stack<Integer> temp = new Stack<>();
       while (st.size()>idx-1) {
        temp.push(st.peek());
        st.pop();
       }
       st.push(x);
       while(temp.size()>0){
            st.push(temp.pop());
       }

       System.out.println(st);
    }
    
}
