import java.util.*;
class profit {
    public static void main(String[] args) {
        
    
    int arr[]={7,5,4,3,2};
        
    int buy=arr[0];
    int gain=0;
    for(int i=1;i<arr.length;i++){
        
        if(arr[i]<buy){
            buy=arr[i];
        }
        int profit=arr[i]-buy;
        if(profit>gain){
            gain=profit;
        }


    }
    System.out.println(gain);
}
}
