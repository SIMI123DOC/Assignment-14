


public class Learner {
    private int id;
    private String name;
    private String course;
    private int score;
    private int registrationOrder;
    private int age;

    public Learner(int id, String name, String course,
                   int score, int registrationOrder, int age) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.score = score;
        this.registrationOrder = registrationOrder;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public int getScore() {
        return score;
    }

    public int getRegistrationOrder() {
        return registrationOrder;
    }

    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Learner)) return false;

        Learner other = (Learner) obj;

        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + course
                + " " + score + " " + registrationOrder;
    }
}