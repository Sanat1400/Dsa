import java.util.Stack;

public class RecursiveStack {
    public static void PushAtButtom(int top , Stack<Integer>gt){
        Stack<Integer> At = new Stack<>();
        while (gt.size()>0) {
            At.push(gt.pop());
        }
        gt.push(top);
        while (At.size()>0) {
            gt.push(At.pop());
        }
    }
    public static void reverse(Stack<Integer>gt ){
        if(gt.size()==1) return ;
        int top = gt.pop();
        reverse(gt);
        PushAtButtom(top,gt);
    }
    public static void main(String[] args) {
    Stack <Integer> st = new Stack<> ();
       st.push(23);
       st.push(45);
       st.push(46);
       st.push(89);
       st.push(67);
     reverse(st);
     System.out.println(st);
    }
    
}
