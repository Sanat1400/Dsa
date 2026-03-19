import java.util.Stack;

public class Basicstack {

    public static void main(String[] args) {
       Stack <Integer> st = new Stack<> ();
       st.push(23);
       st.push(45);
       st.push(46);
       st.push(89);
       System.out.println(st);
       Stack <Integer> st1 = new Stack<>();
       while(st.size()>0){
         st1.push(st.peek());
         st.pop();
       }
       System.out.println(st1);
       Stack <Integer> st2 = new Stack<>();
       while (st1.size()>0) {
        st2.push(st1.peek());
        st1.pop();
        
       }
       System.out.println(st2);
    }
}