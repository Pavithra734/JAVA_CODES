import java.util.Scanner;
class IfElseIfExample {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(num > 0) {
            System.out.println("Value is positive");
        }
        else if(num < 0) {
            System.out.println("Value is negative");
        }
        else {
            System.out.println("Value is zero");
        }

    }
}
