package ir.app.tadabor.handler;

import java.util.ArrayList;

public class PageManagment
{
    private static ArrayList<Integer> page =new ArrayList<>();

    public static void Push(int pageid)
    {
        page.add(pageid);
    }

    public static int Pop()
    {
        var id =page.get(page.size()-1);
        page.remove(page.size()-1);
        return  id;
    }
}
