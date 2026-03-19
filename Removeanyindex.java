import java.util.Stack;

public class Removeanyindex {
    public static void main(String[] args) {
         Stack <Integer> st = new Stack<> ();
       st.push(23);
       st.push(45);
       st.push(46);
       st.push(89);
       st.push(67);
       int idx = 2;
       Stack<Integer> temp = new Stack<>();
       while (st.size()>idx) {
        temp.push(st.pop());
        
       }
       st.pop();
       while (temp.size()>0) {
        st.push(temp.pop());
       }
       System.out.println(st); 
    }
    
}
