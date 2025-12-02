package org.example;

public class Exercise2 {
    public static int getDigitCount(int a){
        if(a>=0) {
            return String.valueOf(a).length();
        } else {
            return -1;
        }
    }

    public static int reverse(int b){
        String result = "";
        if(b<0){

            System.out.print("-");
            for(int i = String.valueOf(b).substring(1).length(); i>0; i--) {
                String w = String.valueOf(String.valueOf(b).charAt(i));
                result = result + w;
            }
            return Integer.parseInt(result);
        } else {
            for(int i = String.valueOf(b).substring(1).length(); i>-1; i--) {
                String w = String.valueOf(String.valueOf(b).charAt(i));
                result = result + w;
            }
            return Integer.parseInt(result);
        }
    }

    public static String numberToWords(int c){
        if(c>0){
            for(int i=0; i<String.valueOf(c).length(); i++){
                int w = Character.getNumericValue(String.valueOf(c).charAt(i));
                if(w==1){
                    System.out.print("one ");
                } else if (w==2) {
                    System.out.print("two ");
                } else if (w==3) {
                    System.out.print("three ");
                } else if (w==4) {
                    System.out.print("four ");
                } else if (w==5) {
                    System.out.print("five ");
                } else if (w==6) {
                    System.out.print("six ");
                } else if (w==7) {
                    System.out.print("seven ");
                } else if (w==8) {
                    System.out.print("eight ");
                } else if (w==9) {
                    System.out.print("nine ");
                } else if (w==0) {
                    System.out.print("zero ");
                }
            }
        } else {
            return "Invalid number";
        }
        return "";
    }

    public static void main() {
        System.out.println(getDigitCount(0));
        System.out.println(getDigitCount(123));
        System.out.println(getDigitCount(-12));
        System.out.println(getDigitCount(5200));

        System.out.println(reverse(-1234));
        System.out.println(reverse(1212));
        System.out.println(reverse(1234));
        System.out.println(reverse(100));

        System.out.println(numberToWords(123));
        System.out.println(numberToWords(1010));
        System.out.println(numberToWords(1000));
        System.out.println(numberToWords(-12));
    }
}