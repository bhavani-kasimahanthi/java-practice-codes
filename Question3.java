import java.util.*;
public class Question3 {
    public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    Headsets[] h=new Headsets[4];
    for(int i=0;i<h.length;i++){
     String name=s.nextLine();
     String brand=s.nextLine();
     int price=s.nextInt();
     boolean available=s.nextBoolean();
     s.nextLine();
     h[i]=new Headsets(name, brand, price, available);
    } String bb=s.nextLine();
    int sum=p(h,bb);
    System.out.println(sum);
    s.close();
    }
   static int p(Headsets[] h,String bb){
    int sum=0;
    for(int i=0;i<h.length;i++){
        if(h[i].getbrand().equalsIgnoreCase(bb)){
            sum+=h[i].getprice();
        }
    }return sum;
   }
}
class Headsets{
    private String name;
    private String brand;
    private int price;
    private boolean available;
    Headsets(String name,String brand,int price,boolean available){
        this.name=name;
        this.brand=brand;
        this.price=price;
        this.available=available;
    }
    String getname(){
        return name;
    }
    String getbrand(){
        return brand;
    }
    int getprice(){
        return price;
    }
    boolean getavailable(){
        return available;
    }
}