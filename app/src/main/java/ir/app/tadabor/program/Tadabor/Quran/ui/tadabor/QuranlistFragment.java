package ir.app.tadabor.program.Tadabor.Quran.ui.tadabor;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterViewCermanyList;
import ir.app.tadabor.adapter.AdapterViewQuranList;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Tadabor.Quran.Sureh;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Cermany.Cermany;
import ir.app.tadabor.program.Cermany.CermanyViewModel;
import ir.app.tadabor.program.Tadabor.Quran.QuranViewModel;

public class QuranlistFragment extends Fragment
{
    RecyclerView recyclerview_quran_list;
    ArrayList<Sureh> surehlist;

    OnItemClick onclickitem;

    public QuranlistFragment(OnItemClick onclickitem)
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

        return inflater.inflate(R.layout.fragment_quranlist, container, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        LinearLayoutManager layoutQuranlist= new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerview_quran_list = view.findViewById(R.id.recyclerview_quran_list);
        recyclerview_quran_list.setLayoutManager(layoutQuranlist);
        recyclerview_quran_list.setHasFixedSize(true);

        //===========================================================>

        QuranViewModel viewModel = new ViewModelProvider(requireActivity()).get(QuranViewModel.class);

        //============================================================>

        viewModel.getsurehlist().observe(getViewLifecycleOwner(), new Observer<ArrayList<Sureh>>()
        {
            @Override
            public void onChanged(ArrayList<Sureh> list) {
                if (list != null) {
                    surehlist =new ArrayList<>();
                    surehlist.addAll(list);
                    LoadList(view,1);
                }
            }
        });
    }
    private  void LoadList(View view, int Type)
    {
        if(surehlist!=null && Type==1)
        {
            AdapterViewQuranList adviewquranlist = new AdapterViewQuranList(getContext(),surehlist,onclickitem);
            recyclerview_quran_list.setAdapter(adviewquranlist);
            adviewquranlist.notifyDataSetChanged();
        }
    }

}