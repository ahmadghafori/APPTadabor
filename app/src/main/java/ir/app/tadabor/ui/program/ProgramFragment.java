package ir.app.tadabor.ui.program;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import ir.app.tadabor.R;
import ir.app.tadabor.program.Campaign.Campaign;
import ir.app.tadabor.program.Cermany.Cermany;
import ir.app.tadabor.program.Garargah.Garargah;
import ir.app.tadabor.program.IO.IOTadabor;
import ir.app.tadabor.program.Media.Media;
import ir.app.tadabor.program.Shop.Shops;
import ir.app.tadabor.program.Tadabor.Quran.Quran;

public class ProgramFragment extends Fragment
{
    private LinearLayout StartQuran;
    private LinearLayout StartHandsel;
    private LinearLayout StartMedia;
    private LinearLayout StartIOs;
    private LinearLayout StartCampaign;

    public ProgramFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_program, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        LinearLayout startCermany = view.findViewById(R.id.StartCermany);
        startCermany.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), Cermany.class);
            startActivity(intent);
        });

        StartQuran = view.findViewById(R.id.StartQuran);
        StartQuran.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), Quran.class);
            startActivity(intent);
        });

        StartHandsel =view.findViewById(R.id.StartHandsel);
        StartHandsel.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), Garargah.class);
            startActivity(intent);
        });

        StartCampaign = view.findViewById(R.id.StartCampaign);
        StartCampaign.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), Campaign.class);
            startActivity(intent);
        });

        StartMedia = view.findViewById(R.id.StartMedia);
        StartMedia.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), Media.class);
            startActivity(intent);
        });

        LinearLayout startShop = view.findViewById(R.id.StartShop);
        startShop.setOnClickListener(v -> {
           Intent intent = new Intent(getContext(), Shops.class);
            startActivity(intent);
        });

        StartIOs = view.findViewById(R.id.StartIO);
        StartIOs.setOnClickListener(v -> {
            //Intent intent = new Intent(getContext(), IOTadabor.class);
            //startActivity(intent);
        });

    }
}