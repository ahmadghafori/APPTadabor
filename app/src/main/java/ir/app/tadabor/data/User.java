package ir.app.tadabor.data;

public class User {
    private int id;
    private String username;
    private String password;
    private int personID;

    public User(int id, String username, String password,int personid) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.personID = personid;
    }

    public int getId() {
        return id;
    }
    public int getPersonId() {
        return personID;
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

