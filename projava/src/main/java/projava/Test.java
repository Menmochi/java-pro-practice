package projava;

public class Test {
    public static void main(String[] args) {
        var test = new Test();
        try {
            System.out.println(test.isSummerOlympicYear(2033));
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    /**
     * オリンピックは4年に1度開催されるため、年が4で割り切れる場合はオリンピックの年とする。
     *
     * @param year 西暦年
     * @return yearがオリンピックの年であればtrue、そうでなければfalse
     * @throws IllegalArgumentException yearが2032より後の年の場合
     */
    public boolean isSummerOlympicYear(int year) throws IllegalArgumentException {
        if (year < 1896) {
            return false;
        }
        if (year == 1916 || year == 1940 || year == 1944 || year == 2020) {
            return false;
        }
        if (year == 2021) {
            return true;
        }
        if (2032 < year) {
            throw new IllegalArgumentException("2032年より後の年は指定できません" + year);
        }
        return year % 4 == 0;
    }
}
