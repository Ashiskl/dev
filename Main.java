//String str=bababc
//output :b2a2b1c1
//list={2,8,9,10,16,62,7} output will be the sum of square of all even numbers
//group a list of emp objects by dept and find the highest salary of each dept 
import java.util.*;
import java.util.ArrayList;
class Main{
    public static void main(String[] args){
        ArrayList<Integer> list1= new ArrayList<>();
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            list1.add(sc.nextInt());
        }
        int sum= list1.stream().filter(x->x%2==0).mapToInt(x->x*x).sum();
        System.out.println(sum);

        

    }
}