import java.util.*;
public class Perfectnum {
    public static void main(String[] args) {
    Perfectnum sn=new Perfectnum();
    Scanner s=new Scanner(System.in);
    int n=s.nextInt();
    int o=n;
    int sum=sn.div(n);
    System.out.println(sum==o?"yes":"no");
    s.close();
    }
   public int div(int x){
    int m=0;
    for(int i=1;i<x;i++){
        if(x%i==0){
            m+=i;
        }
    }return m;
   }
}
