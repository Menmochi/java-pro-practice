package projava;

import java.util.Arrays;

public class P13_2 {
    public static void main(String[] args) {
        int[] data = {3, 6, 9, 4, 2, 1, 5};
        int[] result = new int[data.length];
        int prev = 0;
        for (int i = 0; i < data.length; i++) {
            if (i == data.length - 1) {
                result[i - 1] = data[i];  // result[5]を設定
                result[i] = data[i];      // result[6]を設定
                continue;
            }
            if (i != 0) {
                if (prev < data[i]) {
                    result[i - 1] = data[i];
                } else {
                    result[i - 1] = prev;
                }
            }
            prev = data[i];
        }
        System.out.println(Arrays.toString(result));
    }
}
