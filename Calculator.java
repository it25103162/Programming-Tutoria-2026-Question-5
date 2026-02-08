public class Calculator {

    // Add two integers and return result
    public int add(int a, int b) {
        return a + b;
    }

    // Multiply two integers and return result
    public int multiply(int a, int b) {
        return a * b;
    }

    // Square a number 
    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // (3 * 4 + 5 * 7)²
        int product1 = calc.multiply(3, 4);     
        int product2 = calc.multiply(5, 7);    
        int sum1 = calc.add(product1, product2); 
        int result1 = calc.square(sum1);        
        System.out.println("Expression 1: (3 * 4 + 5 * 7)²");
        System.out.println("Result: " + result1);
        System.out.println();

        //  (4 + 7)² + (8 + 3)²
        int sum2 = calc.add(4, 7);              
        int square1 = calc.square(sum2);       
        int sum3 = calc.add(8, 3);             
        int square2 = calc.square(sum3);        
        int result2 = calc.add(square1, square2); 

        System.out.println("Expression 2: (4 + 7)² + (8 + 3)²");
        System.out.println("Result: " + result2);
    }
}
