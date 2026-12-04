


public class Course implements Comparable<Course> {

    private String courseName;
    private int capacity;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public int compareTo(Course other) {
        return this.courseName.compareTo(other.courseName);
    }

    @Override
    public String toString() {
        return courseName + " - Capacity: " + capacity;
    }
}