import java.util.*;
public class Question2 {
    public static void main(String []args){
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int c=0;
        for(int i=0;i<x.length();i++){
            if(x.charAt(i)>='a' && x.charAt(i)<='z'){
                 c+=1;
            }
        }
        System.out.println(c);
        s.close();
    }
}
