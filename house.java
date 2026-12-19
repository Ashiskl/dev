import java.util.*;

public class house {
    public static void main(String[] args) {

        String str = new String("the sky is blue");

        String[] s = str.split(" ");

        for (int i = s.length - 1; i >= 0; i--) {
            System.out.println(s[i]);
        }
    }
}