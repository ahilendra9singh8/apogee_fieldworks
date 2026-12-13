package fieldworks.DSA.BitManipulation;

public class Fundamentals {
    public static void main(String[] args) {
//        1. ConvertDecimalToBinary
//        int decimal = 13;
//        String binary = convertDecimalToBinary(decimal);
//        System.out.println(binary);

//        2. ConvertBinaryToDecimal
//        String binary2 = "1101";
//        int Decimal2 = convertBinaryToDecimal(binary2);
//        System.out.println(Decimal2);

//        3. Swap Two Numbers using XOR
//        int a = 5;
//        int b = 6;
//        swapTwoNumbers(a, b);

//        4. check if ith bit set or not
//        int N = 13;
//        int i = 2;

//        4.1:- Broute force
//        convert to binary than check(watch video if needed)

//        4.2:-> using left shift and right shift
//        // Approach 1: Left Shift
//        if ((N & (1 << i)) != 0) {
//            System.out.println("Left Shift: SET");
//        } else {
//            System.out.println("Left Shift: NOT SET");
//        }
//
//        // Approach 2: Right Shift
//        if (((N >> i) & 1) == 1) {
//            System.out.println("Right Shift: SET");
//        } else {
//            System.out.println("Right Shift: NOT SET");
//        }

//        5.set Ith bit
//        5.1:- Broute force

//        5.2:-> using bit(left shift oprator)
//        int N = 9;
//        int i = 2;
//
//        int result = N | (1 << i);
//
//        System.out.println("Original N: " + N);
//        System.out.println("After setting ith bit: " + result);

//        6. clear Ith bit
//        6.1:- Broute force

//        6.2
//        int N =13;
//        int i=2;
//        int result = N & ~(1<<i);
//        System.out.println("Original N: " + N);
//        System.out.println("After setting ith bit: " + result);

//        7.Toggle ith bit
//        7.1:- Broute Force
//        7.2
//        int N = 13;
//        int i = 2;
//        int result = N ^ (1 << i);
//        System.out.println(result);

//        8. Remove the last set bit (rightmost)
//        8.1:- Broute Force
//        8.2:-
//        int N = 40;
//        int result = N & N-1;

//        9.check if the number is a power of 2
//        int N = 16;
//        int result = N & N - 1;
//        if (result == 0) {
//            System.out.println("yes");
//        } else {
//            System.out.println("no");
//        }

//        10. Count the number of set bits

//        11.
    }

    private static int convertBinaryToDecimal(String binary2) {
        int decimal = 0;
        int p2 = 1;
        for (int i = binary2.length() - 1; i >= 0; i--) {
            int num = binary2.charAt(i) - '0';
            if (num != 0) {
                decimal = decimal + p2;
            }
            p2 = p2 * 2;
        }
        return decimal;
    }

    private static String convertDecimalToBinary(int decimal) {
        String result = "";
        while (decimal > 0) {
            int rem = decimal % 2;
            result = rem + result;
            decimal = decimal / 2;
        }
        return result;
    }

    private static void swapTwoNumbers(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println(a);
        System.out.println(b);
    }
}
