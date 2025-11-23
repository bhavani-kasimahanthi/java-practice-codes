import java.util.*;
class Fibonacci{
 public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    int a=0;
    int n=s.nextInt();
    int b=1;
    int c=0;
    if(n==1){
      System.out.println(0);
    }
    else if(n==2){
System.out.println(1);
    }
    else{
    for(int i=2;i<=n;i++){
      c=a+b;
      a=b;
      b=c;
    }System.out.println(c);
   }
    s.close();
 }
}