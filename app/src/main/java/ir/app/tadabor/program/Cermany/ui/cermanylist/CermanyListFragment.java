package ir.app.tadabor.program.Cermany.ui.cermanylist;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSliderCermany;
import ir.app.tadabor.adapter.AdapterViewCermanyList;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Cermany.CermanyViewModel;

public class CermanyListFragment extends Fragment
{
    private RecyclerView recyclerview_cermanylist;
    private ViewPager2 viewPager;
    private Handler handler;
    private Runnable runnable;
    //===============================================
    ArrayList<CermanyItem> cermanylist;
    ArrayList<CermanySlider> cermanyslider;

    OnItemClick onclickitem;

    public  CermanyListFragment(OnItemClick onclickitem)
    {
        this.onclickitem = onclickitem;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().finish();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), callback);

        return inflater.inflate(R.layout.fragment_cermany_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        LinearLayoutManager layoutManagercermanylist= new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerview_cermanylist = view.findViewById(R.id.recyclerview_cermany_list);
        recyclerview_cermanylist.setLayoutManager(layoutManagercermanylist);
        recyclerview_cermanylist.setHasFixedSize(true);

        viewPager = view.findViewById(R.id.viewPager_cermanylist_slider);

        //===========================================================>

        CermanyViewModel viewModel = new ViewModelProvider(requireActivity()).get(CermanyViewModel.class);

        //============================================================>

        viewModel.getcermanylist().observe(getViewLifecycleOwner(), new Observer<ArrayList<CermanyItem>>() {
            @Override
            public void onChanged(ArrayList<CermanyItem> cermanylistview) {
                if (cermanylistview != null) {
                    cermanylist =new ArrayList<>();
                    cermanylist.addAll(cermanylistview);
                    LoadList(view,1);
                }
            }
        });

        viewModel.getcermanyslider().observe(getViewLifecycleOwner(), new Observer<ArrayList<CermanySlider>>() {
            @Override
            public void onChanged(ArrayList<CermanySlider> cermanySliders) {
                if (cermanySliders != null) {
                    cermanyslider =new ArrayList<>();
                    cermanyslider.addAll(cermanySliders);
                    LoadList(view,2);
                }
            }
        });
    }

    @SuppressLint("NotifyDataSetChanged")
    private  void LoadList(@NonNull View view,int Type)
    {
        if(cermanylist!=null && Type==1)
        {
            AdapterViewCermanyList adviewcermanylist = new AdapterViewCermanyList(getContext(),cermanylist,onclickitem);
            recyclerview_cermanylist.setAdapter(adviewcermanylist);
            adviewcermanylist.notifyDataSetChanged();
        }

        if(cermanyslider!=null && Type==2)
        {
            AdapterImageSliderCermany adslidercermany = new AdapterImageSliderCermany(getContext(),cermanyslider);
            viewPager.setAdapter(adslidercermany);
            adslidercermany.notifyDataSetChanged();

            if(handler==null)
            {
                if(cermanyslider.size()>0) {
                    viewPager.setVisibility(View.VISIBLE);
                    handler = new Handler(Looper.getMainLooper());
                    runnable = new Runnable() {
                        @Override
                        public void run() {
                            int currentItem = viewPager.getCurrentItem();
                            viewPager.setCurrentItem((currentItem + 1) % cermanyslider.size());
                            handler.postDelayed(this, 6000);
                        }
                    };
                    handler.postDelayed(runnable, 6000);
                }
                else
                {
                    viewPager.setVisibility(View.GONE);
                }
            }
        }
    }
}