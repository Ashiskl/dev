import java.util.*;
class check{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> stack= new Stack<>();
        String str = sc.nextLine();
        for(int i=0;i<str.length();i++){
            char ch= str.charAt(i);
            if(ch == '[' || ch == '(' || ch == '{' ){
                stack.push(ch);
            }
            
            else if(ch==']'||ch==')'||ch=='}'){
                if(stack.isEmpty()){
                    System.out.println("wrong");
                    return ;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {

                    System.out.println("Wrong");
                    return;
                }
            }
        }

        if (stack.isEmpty()) {
            System.out.println("Correct");
        } else {
            System.out.println("Wrong");
        }
    }
}