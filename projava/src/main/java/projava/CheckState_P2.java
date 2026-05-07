package projava;

public class CheckState_P2 {

    enum FloatState {
        START, INT, FRAC_START, FRAC, ZERO, FRAC_ZERO, MINUS
    }

    static boolean check(String data) {
        var state = FloatState.START;
        for (char ch : data.toCharArray()) {
            switch (state) {
                case START -> {//開始
                    if (ch == '0') {
                        state = FloatState.ZERO;
                    } else if (ch >= '1' && ch <= '9') {
                        state = FloatState.INT;
                    } else if (ch == '-') {
                        state = FloatState.MINUS;
                    } else {
                        return false;
                    }
                }
                case MINUS -> {
                    if (ch == '0') {
                        state = FloatState.ZERO;
                    } else if (ch >= '1' && ch <= '9') {
                        state = FloatState.INT;
                    } else {
                        return false;
                    }
                }
                case ZERO -> {
                    if (ch == '.') {
                        state = FloatState.FRAC_START;
                    } else {
                        return false;
                    }
                }
                case INT -> {
                    if (ch >= '0' && ch <= '9') {
                        state = FloatState.INT;
                    } else if (ch == '.') {
                        state = FloatState.FRAC_START;
                    } else {
                        return false;
                    }
                }
                case FRAC_START -> {
                    if (ch >= '1' && ch <= '9') {
                        state = FloatState.FRAC;
                    } else if (ch == '0') {
                        state = FloatState.FRAC_ZERO;
                    } else {
                        return false;
                    }
                }
                case FRAC_ZERO, FRAC -> {
                    if (ch >= '1' && ch <= '9') {
                        state = FloatState.FRAC;
                    } else {
                        return false;
                    }
                }
            }
        }
        return switch (state) {
            case ZERO, INT, FRAC -> true;
            default -> false;
        };
    }

    public static void main(String[] args) {
        System.out.println(check("-123"));
        System.out.println(check("--123"));
        System.out.println(check("--123"));
        System.out.println(check("-12-3"));
    }
}

