package ir.app.tadabor.program.Media.ui.media;

import android.content.Context;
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
import java.util.ArrayList;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSlider;
import ir.app.tadabor.adapter.AdapterViewMediaSugec;
import ir.app.tadabor.adapter.AdapterViewMediaTop;
import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.interfaceitem.OnMediaPlayRequest;
import ir.app.tadabor.program.Media.MediaViewModel;


public class MediaMediaFragment extends Fragment
{
    private CustomProgressDialog progressDialog;
    RecyclerView recyclerview_top,recyclerview_Sugec;
    ViewPager2 viewPager;

    //======================================
    private OnMediaPlayRequest playAudioRequest;
    //======================================

    public MediaMediaFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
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

        return inflater.inflate(R.layout.fragment_media_media, container, false);
    }


    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        MediaViewModel viewModel = new ViewModelProvider(requireActivity()).get(MediaViewModel.class);

        progressDialog = new CustomProgressDialog(getContext());
        viewModel.getisLoading().observe(getViewLifecycleOwner(),isLoading->
        {
            if (isLoading) {
                progressDialog.show();
            } else {
                progressDialog.dismiss();
            }
        });

        viewModel.GetData_MediaList();
        viewModel.GetData_SliderList();

        viewModel.getslider().observe(getViewLifecycleOwner(), new Observer<ArrayList<Slider>>() {
            @Override
            public void onChanged(ArrayList<Slider> sliders)
            {
                viewPager = view.findViewById(R.id.framelayout_media_slider);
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
            }
        });

        viewModel.getmediaexplorerlist().observe(getViewLifecycleOwner(), new Observer<ArrayList<Media>>() {
            @Override
            public void onChanged(ArrayList<Media> media)
            {
                LinearLayoutManager layoutManageSugec = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
                recyclerview_Sugec = view.findViewById(R.id.recyclerview_media_suge_aduio);
                recyclerview_Sugec.setLayoutManager(layoutManageSugec);

                AdapterViewMediaSugec advsug = new AdapterViewMediaSugec(getContext(),media,playAudioRequest);
                recyclerview_Sugec.setAdapter(advsug);
                advsug.notifyDataSetChanged();
            }
        });

        viewModel.getmedialist().observe(getViewLifecycleOwner(), new Observer<ArrayList<Media>>() {
            @Override
            public void onChanged(ArrayList<Media> media) {
                GridLayoutManager layoutManagertop = new GridLayoutManager(getContext(), 2, GridLayoutManager.HORIZONTAL, false);
                recyclerview_top = view.findViewById(R.id.recyclerview_media_top_media);
                recyclerview_top.setLayoutManager(layoutManagertop);

                AdapterViewMediaTop advtop = new AdapterViewMediaTop(getContext(),media,playAudioRequest);
                recyclerview_top.setAdapter(advtop);
                advtop.notifyDataSetChanged();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        if (requireActivity() instanceof ir.app.tadabor.program.Media.Media) {
            ((ir.app.tadabor.program.Media.Media) requireActivity()).stopAudioIfPlaying();
        }
    }

    @Override
    public void onAttach(@NonNull Context context)
    {
        super.onAttach(context);
        if (context instanceof OnMediaPlayRequest)
        {
            playAudioRequest = (OnMediaPlayRequest) context;
        }
    }
}