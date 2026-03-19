import java.util.Stack;

public class Displaystack {
    public static void main(String[] args) {
    Stack <Integer> st = new Stack<> ();
       st.push(23);
       st.push(45);
       st.push(46);
       st.push(89);
       st.push(67); 
       Stack<Integer> rt = new Stack<>();
       while (st.size()>0) {
          rt.push(st.pop());
       }

       System.out.println(rt);
       while(rt.size()>0){
          int x = rt.peek();
          System.out.println(x);
             st.push(rt.pop());
             
       }
    }
    
}
