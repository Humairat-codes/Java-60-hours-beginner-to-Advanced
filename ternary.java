import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        String result = num%2==0?"EVEN":"ODD";
        System.out.println(result);
    }
}
