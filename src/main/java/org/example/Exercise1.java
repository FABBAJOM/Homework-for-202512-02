package org.example;
/*
EXAMPLE INPUT/OUTPUT:
getEvenDigitSum(123456789); → should return 20 since 2 + 4 + 6 + 8 = 20
getEvenDigitSum(252); → should return 4 since 2 + 2 = 4
getEvenDigitSum(-22); → should return -1 since the number is negative
*/
public class Exercise1 {
    public static int getEvenDigitSum(int a) {
        /*int e = Character.getNumericValue(String.valueOf(a).charAt(4));return e;*/

        if (a < 0) {
            return -1;
        } else {
            int c = 0;

            for (int i = 0; i<String.valueOf(a).length(); i++) {
                int w = Character.getNumericValue(String.valueOf(a).charAt(i));
                if (w % 2 == 0) {
                    c = c + w;
                }
            }
            return c;
        }
    }
    public static void main(){
        System.out.println(getEvenDigitSum(123456789));
        System.out.println(getEvenDigitSum(252));
        System.out.println(getEvenDigitSum(-22));
    }
}
