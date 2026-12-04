


import java.util.*;

public class WaitlistManager {

    // Earlier registration first.
    // If registration order is same, senior learner first.
    public static PriorityQueue<Learner> createWaitlist() {

        return new PriorityQueue<>(
            Comparator.comparingInt(Learner::getRegistrationOrder)
            .thenComparing(
                Comparator.comparingInt(Learner::getAge).reversed()
            )
        );
    }

    // Remove duplicate registrations using HashSet
    public static int removeDuplicates(
            List<Learner> learners) {

        int originalSize = learners.size();

        Set<Learner> unique = new HashSet<>(learners);

        learners.clear();
        learners.addAll(unique);

        return originalSize - learners.size();
    }

    // Wildcard method: accepts any Course subclass
    public static int calculateCapacity(
            List<? extends Course> courses) {

        int total = 0;

        for (Course c : courses) {
            total += c.getCapacity();
        }

        return total;
    }
}