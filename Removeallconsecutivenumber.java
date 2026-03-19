import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Stack;
public class Removeallconsecutivenumber {
    public static int[]  remove(int [] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            if(st.size()==0 || st.peek()!=arr[i]){
                st.push(arr[i]);
            }
            else if(arr[i] == st.peek()){
                if( i==n-1 || arr[i]!=arr[i+1]){
                    st.pop();
                }          
            }
        }
        System.out.println(st);
        int[] res = new int[st.size()];
        int m= res.length;
        for(int i=m-1;i>=0;i--){
            res[i] = st.pop(); 
        }
        return res; 
    }

    public static void main(String[] args) {
         int [] arr={1,2,2,3,4,4,4,4,5,77,8,8,8};
         int [] res = remove(arr);
         System.out.println(res[1]);
         System.out.println(Arrays.toString(res));
    }
}