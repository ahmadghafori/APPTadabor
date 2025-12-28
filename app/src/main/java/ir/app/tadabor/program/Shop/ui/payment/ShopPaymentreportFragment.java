package ir.app.tadabor.program.Shop.ui.payment;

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
import ir.app.tadabor.adapter.AdapterViewShopReportSales;
import ir.app.tadabor.data.Shops.ReportSales;
import ir.app.tadabor.program.Shop.ShopViewModel;

public class ShopPaymentreportFragment extends Fragment
{
    RecyclerView recyclerview_reportsales;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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

        return inflater.inflate(R.layout.fragment_shop_paymentreport, container, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        ShopViewModel viewModel = new ViewModelProvider(requireActivity()).get(ShopViewModel.class);

        recyclerview_reportsales = view.findViewById(R.id.recyclerview_shop_reportpayment);

        LinearLayoutManager layoutManageSugec = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerview_reportsales.setLayoutManager(layoutManageSugec);
        //recyclerview_reportsales.setHasFixedSize(true);

        viewModel.getreportsales().observe(getViewLifecycleOwner(), new Observer<ArrayList<ReportSales>>() {
            @Override
            public void onChanged(ArrayList<ReportSales> reportSales) {

                AdapterViewShopReportSales adviewreport = new AdapterViewShopReportSales(getContext(),reportSales);
                recyclerview_reportsales.setAdapter(adviewreport);
                adviewreport.notifyDataSetChanged();
            }
        });
    }
}