package projava;

public class P13_3 {
    public static void main(String[] args) {
        var data = "aa0bcd1efg1gg0abc";
        char mode = '3';
        var builder = new StringBuilder();
        for (char ch : data.toCharArray()) {
            if (ch == '0') {
                mode = '0';
                continue;
            } else if (ch == '1') {
                mode = '1';
                continue;
            }
            switch (mode) {
                case '0' -> builder.append(Character.toUpperCase(ch));
                case '1' -> builder.append(Character.toLowerCase(ch));
                default -> builder.append(ch);
            }
        }
        System.out.println(data);
        System.out.println(builder);
    }
}
