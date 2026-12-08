import java.util.*;
class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
System.out.println("1:Pizza.\n2:Burger.\n3:Pasta.\n4:Coffee.");
        System.out.print("Enter your choice : ");
        int option = sc.nextInt();
        String food;
        switch(option){
            case 1:
                food = "Pizza";
                break;
            case 2:
                food = "Burger";
                break;
            case 3:
                food = "Pasta";
                break;
            case 4:
                food = "Coffee";
                break;
            default:
                food ="";              
        }
        System.out.println(food+" for you :)\nPlease Enjoy <3");
    }
}
