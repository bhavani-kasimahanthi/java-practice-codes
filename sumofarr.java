import java.util.*;
public class sumofarr {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String a=s.nextLine();
        String[] ar=a.split(" ");
        int sum=0;
        for(String i:ar){
            sum+=(Integer.parseInt(i));
        }
        System.out.println(sum);
        s.close();
    }
}
