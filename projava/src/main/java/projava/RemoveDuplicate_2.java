package projava;

public class RemoveDuplicate_2 {
    public static void main(String[] args) {
        char prev = 0;
        var data = "abcccbaabcc";

        var builder = new StringBuilder();
        for (char ch : data.toCharArray()) {
            if (ch == prev) {
                continue;
            }
            builder.append(ch);
            prev = ch;
        }
        var result = builder.toString();
        System.out.println(data);
        System.out.println(result);
    }
}
