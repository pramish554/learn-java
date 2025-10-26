import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter ur name :");
        String name = input.nextLine();
        System.out.println("goodmorning" + name);
        System.out.println(name + " tell me ur age");
        int age = input.nextInt();
        System.out.println("thank u ur age is " + age);
        
    }
    
}