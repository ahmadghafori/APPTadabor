package ir.app.tadabor.data.Media;

public class Radio
{
    private int ID;
    private String Name;
    private String Avatar;

    public Radio(int ID, String name, String avatar) {
        this.ID = ID;
        Name = name;
        Avatar = avatar;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAvatar() {
        return Avatar;
    }

    public void setAvatar(String avatar) {
        Avatar = avatar;
    }
}
