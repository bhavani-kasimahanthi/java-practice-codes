import java.util.*;
class primenumrange{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int m=s.nextInt();
        int n=s.nextInt();
        s.close();
        primenumrange p=new primenumrange();
        for(int i=m;i<=n;i++){
           p.prime(i);
        }
        }
    public void prime(int n){
        int c=0;
        for(int i=2;i<n;i++){
            if(n%i==0){
                c+=1;
            }
        }
        if(c==0){
            System.out.println(n);
        }
    }
}
