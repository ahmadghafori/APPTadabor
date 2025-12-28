package ir.app.tadabor.data.Tadabor.Quran;

import java.util.ArrayList;

public class SurehItem
{
    private ArrayList<Ayeh> listayeh;
    private Audio audio;

    public SurehItem(ArrayList<Ayeh> listayeh,Audio audio)
    {
        this.listayeh = listayeh;
        this.audio = audio;
    }

    public SurehItem(ArrayList<Ayeh> listayeh)
    {
        this.listayeh = listayeh;
        this.audio = null;
    }


    public ArrayList<Ayeh> getListayeh() {
        return listayeh;
    }

    public void setListayeh(ArrayList<Ayeh> listayeh) {
        this.listayeh = listayeh;
    }

    public Audio getAudio() {
        return audio;
    }

    public void setAudio(Audio audio) {
        this.audio = audio;
    }
}
