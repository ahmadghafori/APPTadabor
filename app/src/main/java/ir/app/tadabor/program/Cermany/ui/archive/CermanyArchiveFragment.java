package ir.app.tadabor.program.Cermany.ui.archive;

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
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Cermany.CermanyViewModel;

public class CermanyArchiveFragment extends Fragment implements OnItemClick
{
    RecyclerView recyclerview_cermanylist_archive;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().finish();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), callback);

        return inflater.inflate(R.layout.fragment_cermany_archive, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        LinearLayoutManager layoutManagercermanylist= new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerview_cermanylist_archive = view.findViewById(R.id.recyclerview_cermany_list_archive);
        recyclerview_cermanylist_archive.setLayoutManager(layoutManagercermanylist);
        recyclerview_cermanylist_archive.setHasFixedSize(true);

        //===========================================================>

        CermanyViewModel viewModel = new ViewModelProvider(requireActivity()).get(CermanyViewModel.class);

        viewModel.getarchivecermany().observe(getViewLifecycleOwner(), new Observer<ArrayList<CermanyItem>>() {
            @Override
            public void onChanged(ArrayList<CermanyItem> cermanylistview) {
                LoadList(view,cermanylistview);
            }
        });
    }

    private  void LoadList(View view, ArrayList<CermanyItem> cermanylist)
    {
        if(cermanylist!=null)
        {
            AdapterViewCermanyList adviewcermanylist = new AdapterViewCermanyList(getContext(),cermanylist,this);
            recyclerview_cermanylist_archive.setAdapter(adviewcermanylist);
            adviewcermanylist.notifyDataSetChanged();
        }
    }

    @Override
    public void onItemClick(int position) {

    }
}