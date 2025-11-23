import java.util.*;
public class SmallLarge {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String a=s.nextLine();
        String[] ar=a.split(" ");
        int big=Integer.parseInt(ar[0]);
        int small=Integer.parseInt(ar[0]);
        for(String i:ar){
            if(Integer.parseInt(i)>big){
                big=Integer.parseInt(i);
            }
            if(Integer.parseInt(i)<small){
                small=Integer.parseInt(i);
            }
        }System.out.println(big);
        System.out.println(small);
        s.close();
    }
}
