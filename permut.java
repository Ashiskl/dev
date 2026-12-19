public class permut {
    static void permut(String str,String ans){
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            String remain=str.substring(0,i) + str.substring(i+1);
            permut(remain, ans+ch);
        }
    }
    public static void main(String[] args) {
        String str="abc";
        permut(str,"");
    }

    
}
