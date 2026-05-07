package projava;

import java.util.List;

public class InheritSasmple {
    static abstract class User {
        String name;

        User(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        abstract String profile();

        @Override
        public String toString() {
            return profile();
        }
    }

    static class Student extends User {
        @Override
        String profile() {
            return "学生 %s, %d点".formatted(getName(), getScore());
        }

        int score;

        Student(String name, int score) {
            super(name);
            this.name = name;
            this.score = score;
        }

        public int getScore() {
            return score;
        }
    }

    static class Teacher extends User {

        @Override
        String profile() {
            return "先生 %s, 教科%s".formatted(getName(), getSubject());
        }

        String subject;

        Teacher(String name, String subject) {
            super(name);
            this.name = name;
            this.subject = subject;
        }

        public String getSubject() {
            return subject;
        }
    }

    public static void main(String[] args) {
        List<User> people = List.of(
                new User("匿名") {
                    @Override
                    String profile() {
                        return "ダミー";
                    }
                },
                new Student("kis", 80),
                new Teacher("hosoya", "Math"));
        for (var p : people) {
            System.out.printf("こんにちは%sさん%n", p.getName());
            System.out.println(p);
        }
    }
}
