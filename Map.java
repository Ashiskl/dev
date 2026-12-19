import java.util.*;

public class Map {
    public static void main(String[] args) {
        HashMap<String , Integer> map = new HashMap<>();
        IdentityHashMap<String , Integer> map2 = new IdentityHashMap<>();
        String str=new String("ashis");
        String str1=new String("ashis");
        map.put(str,100);
        map.put(str1,300);
        map2.put(str,100);
        map2.put(str1,300);
        System.out.println(map.size());
        System.out.println(map2.size());

    }
}
