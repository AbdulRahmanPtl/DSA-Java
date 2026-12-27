
public class DsaMath {

    static int countNumberDigits(int number){
        int count = 0;

        while (number != 0){ // if number becomes 0 stop
            // elemenating one number and updating 
            number/=10;
            count++; //incrementing count
        }
        return count;
    }

    static int digitsSum(int number){
        int sum = 0;

        while (number != 0){
            // extracting one digit (last)
            int digit = number % 10;
            // updating after extraction
            number/=10;
            // performing addition
            sum+=digit;
        }
        return sum;
    }

    static int reverseNumber(int number){
        int result = 0;

        while (number != 0){
            // extracting last digit 
            int lastDigit = number % 10;
            // updating number 
            number/=10;
            // storing last digit in result
            result = (result*10) + lastDigit; 
        }
        return result;
    }

    static boolean isEven(int number){
        // in short checking if number is even or odd 
        // true is even false is odd
        return number %2 == 0;
    }

    static boolean isPalindrome(int number){
        // palindrome is a number
        // which is same after reversing as original
        // as we already have a function to reverse a number 
        // we will use it.
        return reverseNumber(number) == number;
    }

    static boolean isPrime(int number){
        if (number == 1 || number == 0)
            return false;

        // going from 2 to n
        // optimized condition is checking till sqrt of number 
        // after that there will be repetation.
        for (int i=2; i<=Math.sqrt(number); i++){
            // if it becomes divisible by any number it is not a prime number
            if (number % i ==0)
                return false;
        }
        return true;
    }

    static int factorial(int number){
        int result = 1;
        for (int i = 2; i<= number; i++){
            result*=i;
        }   
        return result;
    }

    static int gcd(int a, int b){
        // we can calculate the gcd using loop
        // but there is an efficient method
        // Using Euclidean Algorithm 
        // Formula: gcd(a,b) = gcd(b, a mod b)

        // int remainder = 0;
        // running until a mob b becomes 0 at b place in gcd(a, b)
        while (b != 0){ 
            int oldB = b;
            b = a % b;
            a = oldB;
        }
        return a;
    }

    static int lcm(int a, int b){
        // Mathematical Formula for LCM
        // lcm (a, b) = a * b / gcd(a, b)
        return (a*b)/gcd(a, b);
    }

    static boolean isArmstrong(int number){
        int orgNumber = number;
        int result = 0;
        while (number != 0){
            int digit = number % 10;
            number/=10;
            result += (digit*digit*digit);
        }
        return result == orgNumber;
    }

    static int powerNumber(int number, int power){
        int result = 1;
        for (int i=1; i<=power; i++)
            result*=number;
        return result;
    }

    static boolean perfectNumber(int number){
        int result = 1;
        // optimizing condition till its square root 
        for (int i=2; i*i<=number; i++){
            if (number %i==0){
                // As factor exist in pairs we got only 1 now
                // which is i now we need j which is i x j
                // j = number / i
                // The reason to use the 2nd factor is as we go 
                // below square root we find the above pair correspond 
                result += i;
                int secondFactor = number / i;
                result+=secondFactor;
            }
        }
        return (result == number);
    }

    static int countEvenDigits(int number){
        int count = 0;
        while (number != 0){
            count = isEven(number%10)? count+1: count;
            number/=10;
        }
        return count;
    }

    static void primeNumber(int number){
        for (int i=2; i<= number; i++){ 
            boolean isNumPrime= isPrime(i);
            if (isNumPrime)
                System.out.print(i+" ");
        }
    }

    public static void main(String[] args) {
        primeNumber(20);
    }
}
