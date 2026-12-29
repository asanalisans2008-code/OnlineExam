import java.util.Objects;

// Abstract parent for everyone who uses the system
public abstract class Person {
    private final int id; // never changes, so it is safe to use in equals()
    private String name;

    public Person(int id, String name) {
        this.id = id;
        setName(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    // Each child class says what its role is
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " #" + id + " " + name;
    }

    // Two people are equal if they have the same class and the same id
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Person other = (Person) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), id);
    }
}
