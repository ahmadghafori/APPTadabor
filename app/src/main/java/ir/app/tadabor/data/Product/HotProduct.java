package ir.app.tadabor.data.Product;

import java.util.ArrayList;

import ir.app.tadabor.data.General.Tag;

public class HotProduct
{
    private long ID;
    private String Image;

    private ArrayList<Tag> taglist;

    public HotProduct(long ID, String image, ArrayList<Tag> taglist) {
        this.ID = ID;
        Image = image;
        this.taglist = taglist;
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public ArrayList<Tag> gettaglist() {
        return taglist;
    }

    public void settaglist(ArrayList<Tag> tagproduct) {
        this.taglist = tagproduct;
    }
}
