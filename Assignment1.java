import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input line: ");
        String input = sc.nextLine();
        sc.close();
        
        System.out.println("\nlexemes\t\tTOKEN NAME");
        System.out.println("------\t\t----------");
        
        int i = 0;
        while (i < input.length()) {
            while (i < input.length() && input.charAt(i) == ' ') {
                i++;
            }
            
            if (i >= input.length()) {
                break;
            }
            
            String lexemes = "";
            while (i < input.length() && input.charAt(i) != ' ') {
                lexemes += input.charAt(i);
                i++;
            }
            
            if (check(lexemes)) {
                System.out.println(lexemes + "\t\tnumber");
            } else {
                System.out.println(lexemes + "\t\tERROR: Unrecognized lexemeseme");
            }
        }
    }

    static boolean check(String s) {
        int i = 0;

        if (i >= s.length() || s.charAt(i) < '0' || s.charAt(i) > '9') {
            return false;
        }
        while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            i++;
        }

        if (i < s.length() && s.charAt(i) == '.') {
            i++;
            if (i >= s.length() || s.charAt(i) < '0' || s.charAt(i) > '9') {
                return false;
            }
            while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                i++;
            }
        }
        
        if (i < s.length() && s.charAt(i) == 'E') {
            i++;
            if (i < s.length() && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
                i++;
            }
            if (i >= s.length() || s.charAt(i) < '0' || s.charAt(i) > '9') {
                return false;
            }
            while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                i++;
            }
        }
        
        return i == s.length();
    }
}
