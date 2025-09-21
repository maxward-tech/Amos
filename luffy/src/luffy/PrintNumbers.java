package luffy;

public class PrintNumbers {
    public static void main(String[] args) {
        int n = 10;
        System.out.println("First " + n + " natural numbers:");
        
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
        
        System.out.println("Done printing numbers.");
    }
}
