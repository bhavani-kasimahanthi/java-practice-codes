import java.util.*;
public class Vowcon {
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    String m=s.nextLine().toLowerCase();
    int count=0;
    for(int i=0;i<m.length();i++){
        String c=String.valueOf(m.charAt(i));
    if(c.equals("a")||c.equals("e")||c.equals("i")||c.equals("o")||c.equals("u")){
        count+=1;
    }}
    System.out.println(count);
    s.close();
    }
}
