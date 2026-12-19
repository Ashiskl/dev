import java.util.*;
public class arr {
    public static void main(String[] args) {
        int arr[]={0,2,3,0,11};
        int[] a= new int[5];
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                a[j]=arr[i];
                j++;
            }

        }
        System.out.println(Arrays.toString(a));

    }
    
}
