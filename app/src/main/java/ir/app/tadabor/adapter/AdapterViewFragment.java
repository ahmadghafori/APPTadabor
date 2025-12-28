package ir.app.tadabor.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;

public class AdapterViewFragment extends FragmentStateAdapter
{
    ArrayList<Fragment> arrayfragment;
    public AdapterViewFragment(@NonNull FragmentActivity fragmentActivity,ArrayList<Fragment> arrayfragment)
    {
        super(fragmentActivity);
        this.arrayfragment = arrayfragment;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return arrayfragment.get(position);
    }

    @Override
    public int getItemCount() {
        return arrayfragment.size();
    }
}
