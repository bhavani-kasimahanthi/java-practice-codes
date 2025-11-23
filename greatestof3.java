import java.util.*;
class greatestof3{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int x1=s.nextInt();
        int x2=s.nextInt();
        int x3=s.nextInt();
        if(x1>x2 && x1>x3){
            System.out.println(x1);
        }
        else if(x2>x1 && x2>x3){
            System.out.println(x2);
        }
        else{
            System.out.println(x3);
        }
        s.close();
    }
}
