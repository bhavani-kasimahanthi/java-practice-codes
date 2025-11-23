import java.util.*;
public class revarr {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String a=s.nextLine();
        String[] ar=a.split(" ");
        String[] arr=new String[ar.length];
        int j=0;
        for(int i=ar.length-1;i>-1;i--){
            arr[j]=ar[i];
            j++;
        }
        for(String k:arr){
            System.out.print(k+" ");
        }

        s.close();
    }
}
