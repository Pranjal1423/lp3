import java.util.*;
public class Fib {

     static int stepRec = 0;
     static int stepItr = 0;

    // Recursive Fibonacci with step count
    static int fibonacci(int n) {
   stepRec++; // function call
    
    if (n <= 1) {
        stepRec++; // base case check
        return n;
    }
    // return fibonacci(n-1)+fibonacci(n-2);

    int a = fibonacci(n - 1);
    int b = fibonacci(n - 2);
    
    stepRec++; // addition operation
    return a + b;
}


    // Iterative Fibonacci with step count
    static void fibonacciIterative(int n) {
        int a = 0, b = 1, c;
        stepItr += 3; // variable assignments

        System.out.println("\nFibonacci Series (Iterative):");
        for (int i = 0; i < n; i++) {
            stepItr++; // loop execution step
            System.out.print(a + " ");
            c = a + b; stepItr++; // addition
            a = b; stepItr++;     // assignment
            b = c; stepItr++;     // assignment
        }
    }

    public static void main(String[] args) {
         
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();


        System.out.println("Fibonacci Series (Recursive):");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        System.out.println("\nRecursive Step Count = " + stepRec);

        fibonacciIterative(n);
        System.out.println("\nIterative Step Count = " + stepItr);
    }
}

//javac Fib.java
//java Fib