package ir.app.tadabor.program.Shop.ui.productgroup;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSlider;
import ir.app.tadabor.adapter.AdapterViewHotProduct;
import ir.app.tadabor.adapter.AdapterViewMediaPerson;
import ir.app.tadabor.adapter.AdapterViewShopProductGroup;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Product.HotProduct;
import ir.app.tadabor.data.Shops.ProductGroup;
import ir.app.tadabor.program.Media.MediaViewModel;
import ir.app.tadabor.program.Shop.ShopViewModel;

public class ShopProductgroupFragment extends Fragment
{
    RecyclerView recyclerview_productgroup;

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().finish();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), callback);

        return inflater.inflate(R.layout.fragment_shop_productgroup, container, false);
    }


    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        ShopViewModel viewModel = new ViewModelProvider(requireActivity()).get(ShopViewModel.class);

        recyclerview_productgroup = view.findViewById(R.id.recyclerview_shop_productgroup);

        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext());
        flexboxLayoutManager.setFlexDirection(FlexDirection.ROW);
        flexboxLayoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);
        recyclerview_productgroup.setLayoutManager(flexboxLayoutManager);
        //recyclerview_productgroup.setHasFixedSize(true);

        viewModel.getproductgrouplist().observe(getViewLifecycleOwner(), new Observer<ArrayList<ProductGroup>>() {
            @Override
            public void onChanged(ArrayList<ProductGroup> productGroups) {
                LoadList(view,productGroups);
            }
        });
    }

    private  void LoadList(View view, ArrayList<ProductGroup> productgroup)
    {
        if(productgroup!=null)
        {
            AdapterViewShopProductGroup adviewcermanylist = new AdapterViewShopProductGroup(getContext(),productgroup);
            recyclerview_productgroup.setAdapter(adviewcermanylist);
            adviewcermanylist.notifyDataSetChanged();
        }
    }
}