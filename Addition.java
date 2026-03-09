public class Addition {
    
    // Method to add two numbers
    public static int add(int num1, int num2) {
        return num1 + num2;
    }
    
    // Method to add three numbers
    public static int add(int num1, int num2, int num3) {
        return num1 + num2 + num3;
    }
    
    // Method to add two double numbers
    public static double add(double num1, double num2) {
        return num1 + num2;
    }


    //testing 1
    //testing 2
    
    public static void main(String[] args) {
        // Test addition of two integers
        int result1 = add(10, 20);
        System.out.println("Addition of 10 and 20: " + result1);
        
        // Test addition of three integers
        int result2 = add(5, 15, 25);
        System.out.println("Addition of 5, 15, and 25: " + result2);
        
        // Test addition of two doubles
        double result3 = add(10.5, 20.3);
        System.out.println("Addition of 10.5 and 20.3: " + result3);
        
        // Taking user input
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("\nEnter first number: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        System.out.println("Sum: " + add(num1, num2));
        scanner.close();
    }
}
