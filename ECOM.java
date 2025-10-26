import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String items;
        Double price;
        int quantity;
        String x = "Rs";
        Double total ;
        
   
        System.out.println("What item do you want to buy?:");
        items = scanner.nextLine();
        System.out.println("how many  " + items + " do you need?");
         quantity = scanner.nextInt();
          
        System.out.println("how much does " + items + " takes?  ");
        price = scanner.nextDouble();
        total = price * quantity;
        System.out.println("your totAL AMOUNT IS " + x + price);
        
        
    }
    
}
