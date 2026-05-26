import java.util.Scanner;
public class LCMProgram {
    static int findHCF(int n1, int n2) {
        int min = n1 < n2 ? n1 : n2;
        for (int i = min; i >= 1; i--) {
            if (n1 % i == 0 && n2 % i == 0) {
                return i;
            }
        }
        return 1;
    }
    static int findLCM(int n1, int n2) {
        int hcf = findHCF(n1, n2);
        return (n1 * n2) / hcf;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n1 = scan.nextInt();
        System.out.print("Enter second number: ");
        int n2 = scan.nextInt();
        int lcm = findLCM(n1, n2);
        System.out.println("LCM is: " + lcm);
    }
}
