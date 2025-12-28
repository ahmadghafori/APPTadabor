package ir.app.tadabor.data.Tadabor.Quran;

public class SurehLoc
{
    private long ID;
    private String Name;
    private String Persian_Name;
    private String English_Name;
    private String Arabic_Name;

    public SurehLoc(long ID, String name, String persian_Name, String english_Name, String arabic_Name) {
        this.ID = ID;
        Name = name;
        Persian_Name = persian_Name;
        English_Name = english_Name;
        Arabic_Name = arabic_Name;
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPersian_Name() {
        return Persian_Name;
    }

    public void setPersian_Name(String persian_Name) {
        Persian_Name = persian_Name;
    }

    public String getEnglish_Name() {
        return English_Name;
    }

    public void setEnglish_Name(String english_Name) {
        English_Name = english_Name;
    }

    public String getArabic_Name() {
        return Arabic_Name;
    }

    public void setArabic_Name(String arabic_Name) {
        Arabic_Name = arabic_Name;
    }
}
