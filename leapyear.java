import java.util.*;
class leapyear{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if(n%400==0 || (n%4==0 && n%100!=0)){
            System.out.println("leap year");
        }else{
            System.out.println("not leap year");
        }
        s.close();
    }
}