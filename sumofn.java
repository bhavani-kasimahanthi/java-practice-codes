import java.util.*;
public class sumofn {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int sum=(n*(n+1))/2;
        //for(int i=0;i<=n;i++){
         //   sum+=i;
        //}
        s.close();
        System.out.println(sum);
    }
}
