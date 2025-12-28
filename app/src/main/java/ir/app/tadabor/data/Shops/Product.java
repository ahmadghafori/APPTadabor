package ir.app.tadabor.data.Shops;

public class Product
{
    private  long ID;
    private  String Name;
    private  float Price;
    private  float Discount;
    private  String Image;

    public Product(long ID, String name, float price, float discount, String image) {
        this.ID = ID;
        Name = name;
        Price = price;
        Discount = discount;
        Image = image;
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

    public float getPrice() {
        return Price;
    }

    public void setPrice(float price) {
        Price = price;
    }

    public float getDiscount() {
        return Discount;
    }

    public void setDiscount(float discount) {
        Discount = discount;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }
}
