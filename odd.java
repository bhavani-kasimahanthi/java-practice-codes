import java.util.*;
public class odd {
    public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    int n=s.nextInt();
    int f=0;
    while(n>0){
        int l=n%10;
        if(l%2==0){
        f+=1;
        }
        n=n/10;
    }
    if(f>=3){
        System.out.println("True");
    }
else{
    System.out.println("False");
} 
s.close();
    }
}
