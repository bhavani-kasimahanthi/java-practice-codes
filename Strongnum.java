import java.util.*;
public class Strongnum {
    public static void main(String[] args) {
        Strongnum sn=new Strongnum();
       Scanner s=new Scanner(System.in);
    int n=s.nextInt();
    int o=n;
    int sum=0;
    while(n>0){
        int l=n%10;
        sum+=sn.fact(l);
        n=n/10; 
    }System.out.println(sum==o?"yes":"no");
    s.close();
    }
    public int fact(int x){
        int m=1;
        for(int i=x;i>=1;i--){
            m*=i;
        }
        return m;
    }
    
}
