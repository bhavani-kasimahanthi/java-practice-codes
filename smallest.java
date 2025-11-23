import java.util.*;
public class smallest {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String a=s.nextLine();
        String[] ar=a.split(" ");
        int small=Integer.parseInt(ar[0]);
        for(String i:ar){
            if(Integer.parseInt(i)<small){
                small=Integer.parseInt(i);
            }
        }
        System.out.println(small);
        s.close();
    }
}
