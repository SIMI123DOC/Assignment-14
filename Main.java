

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // Sample learners
        List<Learner> learners = new ArrayList<>();

        learners.add(new Learner(101, "Arun", "Java", 85, 1, 22));
        learners.add(new Learner(102, "Bala", "Python", 90, 2, 25));
        learners.add(new Learner(103, "David", "Java", 95, 1, 28));
        learners.add(new Learner(104, "Cathy", "Python", 80, 3, 21));
        learners.add(new Learner(105, "Eva", "Java", 88, 2, 24));
        learners.add(new Learner(102, "Bala", "Python", 90, 2, 25));

        System.out.println("Original Learners:");
        learners.forEach(System.out::println);


        //2.Remove duplicates-HashSet
       int removed =
        WaitlistManager.removeDuplicates(learners);

System.out.println("\nDuplicates Removed: " + removed);




        // 1. PriorityQueue
        System.out.println("\n--- WAITLIST ---");

        PriorityQueue<Learner> waitlist =
                WaitlistManager.createWaitlist();

        waitlist.addAll(learners);

        while (!waitlist.isEmpty()) {
            System.out.println(waitlist.poll());
        }

        // 3. Comparable - sort courses
        List<Course> courses = new ArrayList<>();

        courses.add(new Course("Python", 20));
        courses.add(new Course("Java", 30));
        courses.add(new Course("SQL", 15));

        Collections.sort(courses);

        System.out.println("\nCourses using Comparable:");
        courses.forEach(System.out::println);

        // Comparator - course, score, name
        learners.sort(
            Comparator.comparing(Learner::getCourse)
                .thenComparing(
                    Comparator.comparingInt(
                        Learner::getScore).reversed()
                )
                .thenComparing(Learner::getName)
        );

        System.out.println("\nFinal Roster:");
        learners.forEach(System.out::println);

        // 4. TreeSet - sorted by score
        TreeSet<Learner> scoreSet = new TreeSet<>(
            Comparator.comparingInt(Learner::getScore)
                .thenComparingInt(Learner::getId)
        );

        scoreSet.addAll(learners);

        System.out.println("\nTreeSet Sorted by Score:");
        scoreSet.forEach(System.out::println);

        // Wildcard method
        int totalCapacity =
                WaitlistManager.calculateCapacity(courses);

        System.out.println("\nTotal Course Capacity: "
                + totalCapacity);

        // 5. Arrays utility methods
        String[] names = {"David", "Arun", "Eva", "Bala"};

        Arrays.sort(names);

        System.out.println("\nArrays.sort(): "
                + Arrays.toString(names));

        int position = Arrays.binarySearch(names, "Eva");

        System.out.println("Arrays.binarySearch(Eva): "
                + position);

        // Collections.reverse()
        Collections.reverse(learners);

        System.out.println("\nCollections.reverse():");
        learners.forEach(System.out::println);

        // Collections.unmodifiableList()
        List<Learner> readOnlyList =
                Collections.unmodifiableList(learners);

        System.out.println("\nUnmodifiable List:");
        readOnlyList.forEach(System.out::println);

        // Uncomment to test UnsupportedOperationException
        // readOnlyList.add(new Learner(106, "John",
        //     "Java", 70, 4, 23));
    }
}