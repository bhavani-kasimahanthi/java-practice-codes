import java.util.*;
public class lower {
    public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    String a=s.nextLine();
    int c=0;
    for(int i=0;i<a.length();i++){
        char ch=a.charAt(i);
        if(ch>'a'&&ch<'z'){
            c+=1;
        }
    }
System.out.println(c);
    }
}
