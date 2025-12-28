package ir.app.tadabor.data.Handsel;

import java.util.ArrayList;

import ir.app.tadabor.data.General.Slider;

public class HandselSlider
{
    private ArrayList<Handsel> handsel;
    private ArrayList<Slider> slider;

    public HandselSlider(ArrayList<Handsel> handsel, ArrayList<Slider> slider) {
        this.handsel = handsel;
        this.slider = slider;
    }

    public  HandselSlider(){}

    public ArrayList<Handsel> getHandsel() {
        return handsel;
    }

    public void setHandsel(ArrayList<Handsel> handsel) {
        this.handsel = handsel;
    }

    public ArrayList<Slider> getSlider() {
        return slider;
    }

    public void setSlider(ArrayList<Slider> slider) {
        this.slider = slider;
    }
}
