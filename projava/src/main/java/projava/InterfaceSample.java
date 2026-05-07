package projava;

import java.util.List;

public class InterfaceSample {
    interface Named {
        String name();
    }

    record Student(String name, int score) implements Named {
    }

    record staff(String name, String job) implements Named {
    }

    record Teacher(String name, String subject) implements Named {
    }

    static class Passenger implements Named {
        @Override
        public String name() {
            return "通りすがり";
        }
    }

    public static void main(String[] args) {
        var people = List.of(new Student("Kis", 80), new Teacher("Hosoya", "Math"), new Passenger());
        for (var p : people) {
            var n = p.name();
            System.out.printf("こんにちは%sさん%n", n);
        }
    }
}
