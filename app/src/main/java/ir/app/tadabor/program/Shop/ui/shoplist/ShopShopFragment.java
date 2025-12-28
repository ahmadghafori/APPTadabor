package ir.app.tadabor.program.Shop.ui.shoplist;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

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
import ir.app.tadabor.adapter.AdapterViewShopProductGroup;
import ir.app.tadabor.data.Product.HotProduct;
import ir.app.tadabor.data.Shops.ProductGroup;
import ir.app.tadabor.program.Shop.ShopViewModel;

public class ShopShopFragment extends Fragment
{
    RecyclerView recyclerview_hotprodutc,recyclerView_bestproduct,recyclerView_product,recyclerView_productgroup;
    ViewPager2 viewPager;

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

        return inflater.inflate(R.layout.fragment_shop_shop, container, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        ShopViewModel viewModel = new ViewModelProvider(requireActivity()).get(ShopViewModel.class);

        viewPager = view.findViewById(R.id.framelayout_shop_slider);

        AdapterImageSlider adsslider = new AdapterImageSlider(getContext(), viewModel.getslider().getValue());
        viewPager.setAdapter(adsslider);
        adsslider.notifyDataSetChanged();

        Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                int currentItem = viewPager.getCurrentItem();

                if((currentItem+1)<viewModel.getslider().getValue().size())
                    currentItem++;
                else
                    currentItem=0;

                viewPager.setCurrentItem(currentItem);
                handler.postDelayed(this, 9000);
            }
        };
        handler.postDelayed(runnable, 9000);


        recyclerview_hotprodutc = view.findViewById(R.id.recyclerview_shop_product_hot);
        recyclerView_bestproduct = view.findViewById(R.id.recyclerview_shop_product_bestsaler);
        recyclerView_product = view.findViewById(R.id.recyclerview_shop_product_product);
        recyclerView_productgroup = view.findViewById(R.id.recyclerview_shop_product_group);

        GridLayoutManager layoutManagertop = new GridLayoutManager(getContext(), 2, GridLayoutManager.HORIZONTAL, false);
        recyclerView_productgroup.setLayoutManager(layoutManagertop);
        //recyclerView_productgroup.setHasFixedSize(true);
        viewModel.getproductgrouplist().observe(getViewLifecycleOwner(), new Observer<ArrayList<ProductGroup>>() {
            @Override
            public void onChanged(ArrayList<ProductGroup> productGroups) {
                AdapterViewShopProductGroup adviewcermanylist = new AdapterViewShopProductGroup(getContext(),productGroups);
                recyclerView_productgroup.setAdapter(adviewcermanylist);
                adviewcermanylist.notifyDataSetChanged();
            }
        });


        LinearLayoutManager layoutManagehotprodutc = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerview_hotprodutc.setLayoutManager(layoutManagehotprodutc);
        //ecyclerview_hotprodutc.setHasFixedSize(true);

        LinearLayoutManager layoutManagebestproduct = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerView_bestproduct.setLayoutManager(layoutManagebestproduct);
        //recyclerView_bestproduct.setHasFixedSize(true);

        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext());
        flexboxLayoutManager.setFlexDirection(FlexDirection.ROW);
        flexboxLayoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);
        recyclerView_product.setLayoutManager(flexboxLayoutManager);
        //recyclerView_product.setHasFixedSize(true);

        viewModel.getproductlist().observe(getViewLifecycleOwner(), new Observer<ArrayList<HotProduct>>() {
            @Override
            public void onChanged(ArrayList<HotProduct> hotProducts) {
                AdapterViewHotProduct advradio = new AdapterViewHotProduct(getContext(),hotProducts);

                recyclerview_hotprodutc.setAdapter(advradio);
                recyclerView_bestproduct.setAdapter(advradio);
                recyclerView_product.setAdapter(advradio);

                advradio.notifyDataSetChanged();
            }
        });


    }
}