package projava;

public class P13_4 {
    public static void main(String[] args) {
        var input = "ab0c1ba2bc9cd1";

        var result = new StringBuilder();
        char prev = '\0';
        for (char ch : input.toCharArray()) {
            if (Character.isDigit(ch)) {
                int count = ch - '0';
                for (int i = 0; i <= count; i++) {
                    result.append(prev);
                }
            } else {
                result.append(ch);
                prev = ch;
            }
        }
        System.out.println(input);
        System.out.println(result);
    }
}
