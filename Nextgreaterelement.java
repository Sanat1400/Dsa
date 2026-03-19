import java.lang.reflect.Array;
import java.util.Arrays;

public class Nextgreaterelement {
    public static void main(String[] args) {
        int [] arr = {1,3,2,1,8,6,3,4};
        int [] res = new int[arr.length];
         for(int  i=0;i<arr.length;i++){
             res[i] = -1;
            for(int j=i+1; j<arr.length;j++){
                  if(arr[j]>arr[i]){
                    res[i] = arr[j];
                    break;
                  }
            }
         }
         System.out.println(Arrays.toString(res));
    }
    
}
