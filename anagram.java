import java.util.*;
public class anagram{
    public static void main(String[] args) {
        String str1="rat";
        String str2="tar";
        char[] a=str1.toCharArray();
        char[] b=str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if(Arrays.equals(a,b)){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}