package tasks.task4;

public class User {
    private long id;
    private String firstName;
    private String lastName;
    private static Long idManager=0L;

    public User(String firstName, String lastName) {
        this.id = nextId();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    private static Long nextId(){
        setIdManager(getIdManager()+1);
        return getIdManager();
    }

    private static void setIdManager(long idM){
        idManager = idM;
    }
    private static long getIdManager(){
        return idManager;
    }
    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}