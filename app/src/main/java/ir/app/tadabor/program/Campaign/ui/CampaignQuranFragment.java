package ir.app.tadabor.program.Campaign.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSliderCermany;
import ir.app.tadabor.adapter.AdapterViewAyehListPuesh;
import ir.app.tadabor.adapter.AdapterViewCermanyList;
import ir.app.tadabor.data.Book.Sentences;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Campaign.CampaignViewModel;
import ir.app.tadabor.program.Cermany.CermanyViewModel;
import ir.app.tadabor.ui.vitrin.VitrinFragmentViewModel;

public class CampaignQuranFragment extends Fragment
{
    private Button getpuesh,readpuesh;
    private TextView Countayeh,title;
    private ImageView Up,Down;
    private LinearLayout Panelcounter;
    private CampaignViewModel viewModel;
    private int IDPuesh = 0;
    private ValueAnimator animator;
    private RecyclerView ayehlist;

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

        return inflater.inflate(R.layout.fragment_campaign_quran, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        ayehlist = view.findViewById(R.id.recyclerview_ayeh_list);
        ayehlist.setVisibility(View.VISIBLE);

        getpuesh = view.findViewById(R.id.ButtonGetPuehs);
        readpuesh = view.findViewById(R.id.ButtonReadPuehs);
        title = view.findViewById(R.id.Textviewtitle);

        Countayeh = view.findViewById(R.id.NumberYaeh);
        Panelcounter = view.findViewById(R.id.counterpanel);

        viewModel = new ViewModelProvider(requireActivity()).get(CampaignViewModel.class);
        viewModel.CheckDataReservation(Pipline.UserID,Countayeh.getText().toString());

        Up = view.findViewById(R.id.ButtonCountAyehUP);
        Down = view.findViewById(R.id.ButtonCountAyehDown);

        Up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Temp = Countayeh.getText().toString();
                int Number = Integer.parseInt(Temp);
                if(Number<99) {
                    Number++;
                    Countayeh.setText(Integer.toString(Number));
                }
            }
        });

        Down.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Temp = Countayeh.getText().toString();
                int Number = Integer.parseInt(Temp);
                if(Number>1)
                {
                    Number--;
                    Countayeh.setText(Integer.toString(Number));
                }
            }
        });

        readpuesh.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(IDPuesh>0)
                {
                    viewModel.SetRead(Integer.toString(IDPuesh));
                }
            }
        });

        viewModel.getisread().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                if(aBoolean)
                {
                    getpuesh.setVisibility(View.VISIBLE);
                    Panelcounter.setVisibility(View.VISIBLE);
                    readpuesh.setVisibility(View.GONE);
                    title.setVisibility(View.VISIBLE);
                    ayehlist.setVisibility(View.GONE);
                    LinearLayout loadingContainer = view.findViewById(R.id.loading_container);
                    loadingContainer.setVisibility(View.VISIBLE);
                }
            }
        });

        setLoadingProgress(view, true);
        viewModel.getReservationList().observe(getViewLifecycleOwner(), new Observer<ArrayList<Sentences>>() {
            @Override
            public void onChanged(ArrayList<Sentences> sentences) {
                if (sentences != null) {
                    LoadAyeh(view,sentences);
                }
                setLoadingProgress(view, false);
            }
        });

        setLoadingProgress(view,false);

        getpuesh.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                viewModel.getisLoading().observe(requireActivity(), isLoading ->
                {
                    if (isLoading)
                    {
                        setLoadingProgress(view,true);
                    }
                    else
                    {
                        setLoadingProgress(view,false);
                    }
                });

                viewModel.GetDataReservation(Pipline.UserID,Countayeh.getText().toString());
            }
        });
    }

    private void LoadAyeh(@NonNull View view,ArrayList<Sentences> sentences)
    {
        if(sentences.size()>0)
        {
            setLoadingProgress(view, false);
            final LinearLayout loadingContainer = view.findViewById(R.id.loading_container);
            loadingContainer.setVisibility(View.GONE);

            if(sentences.size()>1)
                IDPuesh = sentences.get(1).getIDrez();

            AdapterViewAyehListPuesh adviewayehlist = new AdapterViewAyehListPuesh(getContext(), sentences);
            ayehlist.setLayoutManager(new LinearLayoutManager(getContext()));
            ayehlist.setAdapter(adviewayehlist);

            getpuesh.setVisibility(View.GONE);
            Panelcounter.setVisibility(View.GONE);
            readpuesh.setVisibility(View.VISIBLE);
            title.setVisibility(View.GONE);
            ayehlist.setVisibility(View.VISIBLE);
        }
    }

    private void setLoadingProgress(final View view,boolean status)
    {
        getpuesh.setEnabled(false);
        final LinearLayout loadingContainer = view.findViewById(R.id.loading_container);
        loadingContainer.removeAllViews();

        final int totalLines = 40;
        animator = ValueAnimator.ofInt(0, totalLines);
        animator.setDuration(5000);
        animator.setInterpolator(new LinearInterpolator());

        for (int i = 0; i < totalLines; i++)
        {
            View line = new View(view.getContext());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,LinearLayout.LayoutParams.MATCH_PARENT,1);
            params.setMargins(10, 0, 0, 0);

            line.setLayoutParams(params);
            line.setBackground(ContextCompat.getDrawable(view.getContext(),
                    R.drawable.item_linerloadingof));

            loadingContainer.addView(line);
        }

        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener()
        {
            @Override
            public void onAnimationUpdate(ValueAnimator animation)
            {
                int currentFilledLines = (int) animation.getAnimatedValue();
                for (int i = 0; i < totalLines; i++)
                {
                    View line = loadingContainer.getChildAt(i);
                    line.setBackground(ContextCompat.getDrawable(view.getContext(),
                            i < currentFilledLines ? R.drawable.item_linerloading : R.drawable.item_linerloadingof));
                }
            }
        });

        animator.addListener(new AnimatorListenerAdapter()
        {
            @Override
            public void onAnimationEnd(Animator animation)
            {
                super.onAnimationEnd(animation);
                animator.reverse();
            }
        });

        if(status)
            animator.start();
        else
        {
            getpuesh.setEnabled(true);
            animator.cancel();
            animator.removeAllUpdateListeners();
        }
    }
}