public class Examiner extends Person {
    private String subject;

    public Examiner(int id, String name, String subject) {
        super(id, name);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getRole() {
        return "Examiner";
    }

    @Override
    public String toString() {
        return super.toString() + ", subject: " + subject;
    }
}
