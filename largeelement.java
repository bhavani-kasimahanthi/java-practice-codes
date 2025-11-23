import java.util.*;
public class largeelement {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
    String a=s.nextLine();
    String[] ar=a.split(" ");
    int big=0;
    for(String i:ar){
        if(Integer.parseInt(i)>big){
            big=Integer.parseInt(i);
        }
    }System.out.println(big);
    s.close();
    }
    
}
