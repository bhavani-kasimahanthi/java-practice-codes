import java.util.*;
public class Question4 {
    public static void main(String[] args) {
     Scanner s=new Scanner(System.in);
     Projector[] p=new Projector[4];
     for(int i=0;i<p.length;i++){
        int id=s.nextInt();
        s.nextLine();
        String name=s.nextLine();
        int price=s.nextInt();
        int rating=s.nextInt();
        s.nextLine();
        String availablein=s.nextLine();
        p[i]=new Projector(id, name, price, rating, availablein);
     }int rr=s.nextInt();   
     int ans=pp(p,rr);
     System.out.println(ans);
     s.close();
    }
   static int pp(Projector[] p,int rr){
    int big=p[0].getprice();
    int rrr=0;
    for(int i=0;i<p.length;i++){
        if(p[i].getprice()>big && p[i].getrating()>rr &&  p[i].getavailablein().equalsIgnoreCase("TataCliq")){
            big=p[i].getprice();
            rrr=p[i].getid();
        }
    }return rrr;
    }
}
class Projector{
    private int id;
    private String name;
    private int price;
    private int rating;
    private String availablein;
    Projector(int id,String name,int price,int rating,String availablein){
        this.id=id;
        this.name=name;
        this.price=price;
        this.rating=rating;
        this.availablein=availablein;
    }
    public int getid(){
        return id;
    }
    public String getname(){
        return name;
    }
    public int getprice(){
        return price;
    }
    public int getrating(){
        return rating;
    }
    public String getavailablein(){
        return availablein;
    }
}