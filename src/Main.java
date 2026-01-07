public class Main {
    public static void main(String[] args) {
//        oddOrEven(4);
//        prime(5);
//        System.out.println(Factorial(5));
//        System.out.println(Reverse(1234));
//        isPalindrome(123);
//        Armstrong(153);
//        sumOfDigit(456);
//        countDigit(1234);
//        System.out.println(gcd(48,18));
//        System.out.println(lcm(12,18));
//        perfect(28);
        fib(8);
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
    private static void Armstrong(int a){
        int orginal = a;
        int digit = (int)Math.log10(a)+1;
        int last = 0;
        int result = 0;
        while(a != 0){
            last = a % 10;
            int rem = 1;
            for (int i = 0; i < digit; i++) {
                rem *= last;
            }
            result += rem;
            a /= 10;
        }
        if (orginal == result){
            System.out.println(result + " is a Armstrong Number");
        }
        else {
            System.out.println(result + " Not a Armstrong Number");
        }
    }

    private static void sumOfDigit(int a){
        int result = 0;
        int last = 0;
        while(a != 0){
            last = a % 10;
            result += last;
            a /= 10;
        }
        System.out.println(result);
    }
    private static void countDigit(int s){
//        int digit = 0;
//        while (s != 0){
//            digit++;
//            s /= 10;
//        }
        int digit = (int) Math.log10(s)+1;
        System.out.println(digit);
    }

    private static int gcd(int a,int b){
        int min = Math.min(a,b);
        int max = Math.max(a,b);
        if (min == max){
            return max;
        }
        int sum = max - min;
        return gcd(sum,min);
    }
    private static int lcm(int a,int b){
        return a*b/gcd(a,b);
    }

    private static void perfect(int a){
        int sum = 0;
        for (int i = 1; i < a; i++) {
            if (a % i == 0){
                sum += i;
            }
        }
        System.out.println(sum);
    }

    private static void fib(int limit){
        fibonacci(0,1,limit);
    }

    private static void fibonacci(int a,int b,int limit){
        if (limit == 0){
            return;
        }
        int sum = 0;
        sum += a + b;
        System.out.println(a);
        fibonacci(b,sum,--limit);
    }


}