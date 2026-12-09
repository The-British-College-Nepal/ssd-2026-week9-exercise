
package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamAnalytics {

    public List<Student> getHighScoringStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)
                .collect(Collectors.toList());
    }

    public List<String> getUpperCaseSortedNames(List<Student> students) {
        return students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    public double getAverageGrade(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {
        return IntStream.rangeClosed(startInclusive, endInclusive)
                .map(n -> n * n * n)
                .boxed()
                .collect(Collectors.toList());
    }

    public List<Integer> generateUniqueRandoms(int count) {
        return Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(count)
                .distinct()
                .collect(Collectors.toList());
    }
}
