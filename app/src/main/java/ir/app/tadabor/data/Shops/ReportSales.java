package ir.app.tadabor.data.Shops;

public class ReportSales
{
    private int ID;
    private boolean Watting;
    private boolean Send;
    private boolean Recive;
    private int Count;
    private String DateTime;
    private float Price;

    public ReportSales(int ID, boolean watting, boolean send, boolean recive, int count, String dateTime, float price) {
        this.ID = ID;
        Watting = watting;
        Send = send;
        Recive = recive;
        Count = count;
        DateTime = dateTime;
        Price = price;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public boolean isWatting() {
        return Watting;
    }

    public void setWatting(boolean watting) {
        Watting = watting;
    }

    public boolean isSend() {
        return Send;
    }

    public void setSend(boolean send) {
        Send = send;
    }

    public boolean isRecive() {
        return Recive;
    }

    public void setRecive(boolean recive) {
        Recive = recive;
    }

    public int getCount() {
        return Count;
    }

    public void setCount(int count) {
        Count = count;
    }

    public String getDateTime() {
        return DateTime;
    }

    public void setDateTime(String dateTime) {
        DateTime = dateTime;
    }

    public float getPrice() {
        return Price;
    }

    public void setPrice(float price) {
        Price = price;
    }
}
