
package streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Functional Stream pipelines for Student analytics and numeric streams.
 *
 * Task 1 (Issue #1): Student Stream pipelines.
 * Task 2 (Issue #2): Numeric Stream pipelines.
 * Task 3 (Issue #3): Student filtering and threshold validation.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class StreamAnalytics {

    /**
     * Question 1.2: Returns students with grade strictly greater
     * than StreamConfig.GRADE_THRESHOLD.
     *
     * @param students list of students
     * @return filtered list of high-scoring students
     */
    public List<Student> getHighScoringStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)
                .collect(Collectors.toList());
    }

    /**
     * Question 1.3: Returns student names converted to uppercase
     * and sorted alphabetically.
     *
     * @param students list of students
     * @return sorted uppercase names
     */
    public List<String> getUpperCaseSortedNames(List<Student> students) {
        return students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Question 1.4: Computes the average grade across all students.
     *
     * @param students list of students
     * @return average grade, or 0.0 if empty
     */
    public double getAverageGrade(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * Question 2.1: Computes cubes for integers in the given range.
     *
     * @param startInclusive start value
     * @param endInclusive end value
     * @return list of cubes
     */
    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {
        return IntStream.rangeClosed(startInclusive, endInclusive)
                .map(n -> n * n * n)
                .boxed()
                .collect(Collectors.toList());
    }

    /**
     * Question 2.3: Generates random integers in range 1..5
     * with duplicates removed.
     *
     * @param count number of random draws before deduplication
     * @return list of unique random numbers
     */
    public List<Integer> generateUniqueRandoms(int count) {
        return Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(count)
                .distinct()
                .collect(Collectors.toList());
    }
}
