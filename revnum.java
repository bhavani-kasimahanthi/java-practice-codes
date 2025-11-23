import java.util.*;
public class revnum {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int y=s.nextInt();
        int o=y;
        int rev=0;
        while(y>0){
            int l=y%10;
            rev=(rev*10)+l;
            y=y/10;
        }
        if(rev==o){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
        s.close();
    }
}
