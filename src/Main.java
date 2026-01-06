public class Main {
    public static void main(String[] args) {
        oddOrEven(4);
        prime(5);
        System.out.println(Factorial(5));
        System.out.println(Reverse(1234));
        isPalindrome(123);
    }
    private static void oddOrEven(int a){
        if(a % 2 == 0){
            System.out.println(a + " is Even");
        }
        else{
            System.out.println(a + " is Odd");
        }
    }

    private static void prime(int a){
        for (int i = 2; i < Math.sqrt(a); i++) {
            if (a % i == 0){
                System.out.println(a + " is not prime");
            }
            else{
                System.out.println(a + " is Prime");
            }
        }
    }
    private static int Factorial(int a){
        if(a == 1 || a == 0){
            return 1;
        }
        return a * Factorial(a-1);
    }
    private static int Reverse(int a){
        int sum = 0;
        while(a != 0){
            int digit = (a % 10);
            sum = (sum * 10) + digit;
            a = a / 10;
        }
        return sum;
    }
    private static void isPalindrome(int a){
        if(Reverse(a) == a){
            System.out.println(a + " is palindrome");
        }
        else{
            System.out.println(a + " Not Palindrome");
        }
    }
}