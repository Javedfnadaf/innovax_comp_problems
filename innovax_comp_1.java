import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the name");
        
        String name = sc.next();
        String rev = "";
        
        
        for(int i = 0; i < name.length(); i++){
            
            rev = name.charAt(i) + rev;
            
            
        }
        System.out.println("the reverse of "+name+"  is:  "+rev);
        
        
        
    }
}