import java.util.*;
public class armstrongnum {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int l=String.valueOf(n).length();
        int o=n;
        int sum=0;
        while(n>0){
         int x=n%10;
         sum+=(int) Math.pow(x,l);
         n=n/10;
        }
        if(sum==o){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
        s.close();
    }
}
