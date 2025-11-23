import java.util.*;
public class armrange {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        armrange a=new armrange();
        int m=s.nextInt();
        int n=s.nextInt();
        for(int i=m;i<=n;i++){
            a.sol(i);
        }
        s.close();
    }
    public void sol(int n){
        int l=String.valueOf(n).length();
        int o=n;
        int sum=0;
        while(n>0){
         int x=n%10;
         sum+=(int)Math.pow(x,l);
         n=n/10;
        }
        if(sum==o){
            System.out.println(o);
        }
    }
    
}