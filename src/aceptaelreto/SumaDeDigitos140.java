package aceptaelreto;

import java.util.Scanner;

public class SumaDeDigitos140 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        String input;
        String output = "1";
        int result;
        while (true) {
            input = in.nextLine();
            
            if (input.charAt(0) == '-') {
                break;
            }
            
            output = Character.toString(input.charAt(0));
            result = Character.getNumericValue(input.charAt(0));
            for (int i = 1; i < input.length(); i++) {
                result += Character.getNumericValue(input.charAt(i));
                
                output += " + " + input.charAt(i);
            }
            System.out.println(output + " = " + result);
        }
    }
}