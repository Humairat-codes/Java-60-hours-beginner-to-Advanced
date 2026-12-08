import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if(age>=18)
        {
            System.out.println("ADULT");
        }
        else if(age<18 && age>=1)
        {
            System.out.println("CHILD");
        }
        else if(age <0)
        {
            System.out.println("You have not been born yet");
        }
        else
        {
            System.out.println("You were just born");        
        }
       
    }
}
