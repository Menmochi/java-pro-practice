package projava;

public class P13_1 {
    public static void main(String[] args) {
        var data = "abcde";
        char prev = 0;
        var result = new StringBuilder();
        for (int i = 1; i <= data.length(); i++) {
            if (i % 2 == 0 && i != data.length()) {
                result.append(prev);
                result.append(data.charAt(i - 2));
            } else if (i == data.length()) {
                result.append(data.charAt(i - 1));
            } else {
                prev = data.charAt(i);
            }
        }
        System.out.println(result);
    }
}
