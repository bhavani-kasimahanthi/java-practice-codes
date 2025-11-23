import java.util.Scanner;
public class vowel {
    public static void main(String args[]){
        Scanner s =new Scanner(System.in);
        String a=s.nextLine();
        a=a.toLowerCase();
        int c=0;
        String[] arr=a.split(" ");
        for(String i:arr){
            if(i.charAt(0)=='a' || i.charAt(0)=='e' || i.charAt(0)=='i' || i.charAt(0)=='o' || i.charAt(0)=='u'){
                c++;
            }
        }
        if(c!=0){
            System.out.println(c);
        }else{
            System.out.println("not found");
        }s.close();
    }
}
