package ir.app.tadabor.program.Cermany.ui.search;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterViewCermanyList;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Cermany.CermanyViewModel;

public class CermanySearchFragment extends Fragment implements OnItemClick
{
    RecyclerView recyclerview_cermanylist_search;
    CermanyViewModel viewModel;

    LinearLayout linerlayoutnotfound,linerlayoutclear;

    EditText searchbox;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().finish();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(this, callback);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_cermany_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        LinearLayoutManager layoutManagercermanylist= new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerview_cermanylist_search = view.findViewById(R.id.recyclerview_cermany_list_archive);
        recyclerview_cermanylist_search.setLayoutManager(layoutManagercermanylist);
        recyclerview_cermanylist_search.setHasFixedSize(true);

        //===========================================================>

        viewModel = new ViewModelProvider(requireActivity()).get(CermanyViewModel.class);

        searchbox = view.findViewById(R.id.editbox_cermany_search_box);
        linerlayoutnotfound = view.findViewById(R.id.linerlayout_cermany_search_notfound);
        linerlayoutclear = view.findViewById(R.id.linerlayout_cermany_search_clear);

        linerlayoutclear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchbox.setText("");
                LoadList(view,null);
            }
        });


        searchbox.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                viewModel.ffiltercermany(s.toString());
            }
        });

        viewModel.getfiltercermany().observe(getViewLifecycleOwner(), new Observer<ArrayList<CermanyItem>>() {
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
            if(cermanylist.size()>0) {
                linerlayoutnotfound.setVisibility(View.GONE);
                recyclerview_cermanylist_search.setVisibility(View.VISIBLE);
                AdapterViewCermanyList adviewcermanylist = new AdapterViewCermanyList(getContext(), cermanylist,this);
                recyclerview_cermanylist_search.setAdapter(adviewcermanylist);
                adviewcermanylist.notifyDataSetChanged();
            }
            else
            {
                linerlayoutnotfound.setVisibility(View.VISIBLE);
                recyclerview_cermanylist_search.setVisibility(View.GONE);
            }
        }
        else
        {
            linerlayoutnotfound.setVisibility(View.VISIBLE);
            recyclerview_cermanylist_search.setVisibility(View.GONE);
        }
    }

    @Override
    public void onItemClick(int position) {

    }
}