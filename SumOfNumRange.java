import java.util.*;
public class SumOfNumRange {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int x[]=new int[2];
        for(int i=0;i<2;i++){
            x[i]=s.nextInt();
        }
        
        int sum=0;
        for(int i=x[0];i<=x[1];i++){
            sum+=i;
        }
        System.out.print(sum);
        s.close();
    }
}
