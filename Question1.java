import java.util.*;
public class Question1 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        Resort[] resorts=new Resort[4];
        for(int i=0;i<resorts.length;i++){
            int resortId=s.nextInt();
            s.nextLine();
            String resortName=s.nextLine();
            String category=s.nextLine();
            double price=s.nextDouble();
            double rating=s.nextDouble();
            s.nextLine();
            resorts[i]=new Resort(resortId, resortName, category, price, rating);
        }
        String cc=s.nextLine();
        int avg=findAvgPriceByCategory(resorts,cc);
        if(avg>0){
            System.out.println(avg);
        }else{
             System.out.println("no such category");
        }s.close();

    }
    public static int findAvgPriceByCategory(Resort[] resorts,String category){
        int count=0;
        int avg=0;
        int sum=0;
        for(int i=0;i<resorts.length;i++){
            if(resorts[i].getCategory().equalsIgnoreCase(category) && resorts[i].getRating() > 4){
    System.out.println("Matching Resort: " + resorts[i].getResortName());
    count++;
    sum += resorts[i].getPrice();
}
        }
        if(count!=0){
            avg=sum/count;
        }
        return avg;
    }
}
class Resort{
    private int resortId;
    private String resortName;
    private String category;
    private double price;
    private double rating;
public Resort(int resortId,String resortName,String category,double price,double rating){
    this.resortId=resortId;
    this.resortName=resortName;
    this.category=category;
    this.price=price;
    this.rating=rating;
}
public int getResortId(){
    return resortId;
}
public String getCategory() {
        return category;
    }
    public String getResortName() {
    return resortName;
}


    public double getRating() {
        return rating;
    }
    public double getPrice() {
        return price;
    }
}
