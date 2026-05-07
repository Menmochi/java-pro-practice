package projava;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckFloat {
    Pattern pat = Pattern.compile("(0|[1-9][0-9]*)(\\.[0-9]+)?");

    boolean check(String data) {
        Matcher mat = pat.matcher(data);
        return mat.matches();
    }

    public static void main(String[] args) {
        var check = new CheckFloat();
        System.out.println(check.check(""));
    }
}
