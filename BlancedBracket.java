import java.util.*;

public class BlancedBracket {
    public static boolean check(String st){
        Stack<Character> st1 = new Stack<>();
        for(int i=0;i<st.length();i++){
            char ch = st.charAt(i);
            if(ch=='('){
                st1.push(ch);
            } 
            else{
                if(st1.size()==0) return false;
                if(st1.peek()=='('){
                    st1.pop();
                }
            }
        }
        if(st1.size()>0){
            return  false;
        }
    
        return true;
    }
    public static void main(String[] args) {
        String st ="(())()(";

        boolean x = check(st);
        System.out.println(x);
    }
    
}
