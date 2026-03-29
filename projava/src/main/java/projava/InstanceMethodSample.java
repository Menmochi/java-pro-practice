package projava;

public class InstanceMethodSample {
    record Student(String name, int englishScore, int mathScore) {
        int average() {
            return (englishScore() + mathScore()) / 2;
        }

        void showResult() {
            int averageHuman = average();
            System.out.printf("%sさんの平均点は%d点です%n", name, averageHuman);
        }

        public int maxScore() {
            return Math.max(englishScore(), mathScore());
        }
    }

    public static void main(String[] args) {
        var kis = new Student("Kis", 60, 80);
        kis.showResult();
        int max = kis.maxScore();
        System.out.printf("%sさんの最高点は%d点です", kis.name(), max);
    }

}
