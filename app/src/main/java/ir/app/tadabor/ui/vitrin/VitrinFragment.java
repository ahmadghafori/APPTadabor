package ir.app.tadabor.ui.vitrin;
import static android.app.Activity.RESULT_OK;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;

import java.util.ArrayList;

import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.MainActivityViewModel;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSlider;
import ir.app.tadabor.adapter.AdapterViewAyehListPuesh;
import ir.app.tadabor.adapter.AdapterViewHotCermany;
import ir.app.tadabor.adapter.AdapterViewHotNews;
import ir.app.tadabor.adapter.AdapterViewHotProduct;
import ir.app.tadabor.data.Book.Sentences;
import ir.app.tadabor.data.Cermany.HotCermany;
import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.News.HotNews;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Product.HotProduct;
import ir.app.tadabor.data.Studio.Campaign;
import ir.app.tadabor.handler.PageManagment;
import ir.app.tadabor.handler.VideoPlayer;
import ir.app.tadabor.handler.VideoPlayerActivity;
import ir.app.tadabor.interfaceitem.OnItemClickNews;
import ir.app.tadabor.ui.news.NewsFragment;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class VitrinFragment extends Fragment
{
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private  ArrayList<HotCermany> storylist;
    private Handler handler = null;
    RecyclerView recyclerview_hotcermany,recyclerview_hotnews,recyclerview_hotproduct;
    LinearLayout FrameSliderPuesh,CallDay;
    private PlayerView playerView;
    private ExoPlayer player;
    private TextView sentencesarabic,sentencespersian;

    //===============================================
    ArrayList<HotProduct> hotproductlist;
    private ViewPager2 viewPager;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        PageManagment.Push(R.layout.fragment_vitrin);
        return inflater.inflate(R.layout.fragment_vitrin, container, false);
    }

    public String GetUrlVideo(String ID,int part)
    {
        return UrlService.Server.toString()+UrlService.Media.toString()+"api/File/DownloadFilePartVideo?IDMedia="+ID+"&index="+Integer.toString(part);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        FrameSliderPuesh = view.findViewById(R.id.LinearLayout_Frame_Slider_Puesh);

        MainActivityViewModel viewModel = new ViewModelProvider(requireActivity()).get(MainActivityViewModel.class);
        VitrinFragmentViewModel viewModelvitrin = new ViewModelProvider(requireActivity()).get(VitrinFragmentViewModel.class);

        viewModelvitrin.getCampaignList().observe(getViewLifecycleOwner(), new Observer<ArrayList<Campaign>>() {
            @Override
            public void onChanged(ArrayList<Campaign> campaigns)
            {
                ArrayList<Slider> sliders =new ArrayList<>();
                for (int i=0;i<campaigns.size();i++)
                {
                    sliders.add(new Slider(i,campaigns.get(i).GetBanerMedia(),"",""));
                }

                viewPager = view.findViewById(R.id.framelayout_Slider_Puesh);
                AdapterImageSlider adsslider = new AdapterImageSlider(getContext(), sliders, 1);

                adsslider.setOnItemClickListener(slideId -> {
                    Intent intent = new Intent(getContext(), ir.app.tadabor.program.Campaign.Campaign.class);
                    intent.putExtra("IDCampaign", slideId);
                    startActivity(intent);
                });

                viewPager.setAdapter(adsslider);
                adsslider.notifyDataSetChanged();


                if(handler==null)
                {
                    handler = new Handler(Looper.getMainLooper());
                    Runnable runnable = new Runnable() {
                        @Override
                        public void run() {
                            int currentItem = viewPager.getCurrentItem();

                            if((currentItem+1)<campaigns.size())
                                currentItem++;
                            else
                                currentItem=0;

                            viewPager.setCurrentItem(currentItem);
                            handler.postDelayed(this, 9000);
                        }
                    };
                    handler.postDelayed(runnable, 9000);
                }
            }
        });

        viewModel.getSliderList().observe(getViewLifecycleOwner(), new Observer<ArrayList<HotCermany>>() {
            @Override
            public void onChanged(ArrayList<HotCermany> storylistviewmodel) {
                if (storylistviewmodel != null) {
                    storylist =new ArrayList<>();
                    storylist.addAll(storylistviewmodel);
                    LoadList(view);
                }
            }
        });

        LinearLayoutManager layoutManagerhotnews = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerview_hotnews = view.findViewById(R.id.recyclerview_vitrin_news_list);
        recyclerview_hotnews.setLayoutManager(layoutManagerhotnews);

        sentencesarabic = view.findViewById(R.id.sentencesarabic);
        sentencespersian = view.findViewById(R.id.sentencespersian);
        playerView = view.findViewById(R.id.video_story_handsal);
        CallDay = view.findViewById(R.id.calldayclick);

        viewModelvitrin.getCallOfDay().observe(getViewLifecycleOwner(), new Observer<Sentences>() {
            @Override
            public void onChanged(Sentences sentences) {
                sentencesarabic.setText(sentences.getDocument());
                sentencespersian.setText(sentences.getTranslateDocumnt());

                initPlayer(sentences);
            }
        });

        viewModelvitrin.getNewsList().observe(getViewLifecycleOwner(), new Observer<ArrayList<HotNews>>() {
            @Override
            public void onChanged(ArrayList<HotNews> hotNews) {

                AdapterViewHotNews adviewhotnews = new AdapterViewHotNews(getContext(), hotNews, new OnItemClickNews()
                {
                    @Override
                    public void onItemClick(HotNews item)
                    {
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("news", item);

                        Fragment newFragment = new NewsFragment();
                        newFragment.setArguments(bundle);

                        requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.fragment_layout, newFragment).addToBackStack(null).commit();
                    }
                });
                recyclerview_hotnews.setAdapter(adviewhotnews);
                adviewhotnews.notifyDataSetChanged();
            }
        });

        LinearLayoutManager layoutManagerhotproduct = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerview_hotproduct = view.findViewById(R.id.recyclerview_vitrin_product_list);
        recyclerview_hotproduct.setLayoutManager(layoutManagerhotproduct);

        viewModelvitrin.GetCampaign();
        viewModelvitrin.GetTopNews();
        viewModelvitrin.GetCallOfTheDay();
    }

    private void initPlayer(Sentences sentences) {

        String url =GetUrlVideo(sentences.getMedia(),0);

        // 1) سازنده پلیر
        player = new ExoPlayer.Builder(getContext()).build();
        playerView.setPlayer(player);

        // 2) تنظیمات mute / لوپ / autoplay
        player.setRepeatMode(Player.REPEAT_MODE_ONE);
        player.setVolume(0f);           // بی‌صدا
        player.setPlayWhenReady(true);  // خودکار پخش

        DefaultHttpDataSource.Factory httpFactory = new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(true); // مهم برای 301 http->https
        DefaultDataSource.Factory dataSourceFactory = new DefaultDataSource.Factory(getContext(), httpFactory);

        MediaItem mediaItem = MediaItem.fromUri(Uri.parse(url));
        player.setMediaItem(mediaItem);
        player.prepare();

        CallDay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(getContext(), VideoPlayer.class);
                intent.putExtra("Media_ID", Long.parseLong(sentences.getMedia()));
                intent.putExtra("Cermany_ID", 0);
                intent.putExtra("position", 0);
                intent.putExtra("Story", true);
                startActivity(intent);
                //StoryModalFragment modal = new StoryModalFragment();
                //modal.show(((AppCompatActivity) getContext()).getSupportFragmentManager(), "story_modal");
            }
        });
    }

    @SuppressLint("NotifyDataSetChanged")
    private  void LoadList(@NonNull View view)
    {
        LinearLayoutManager layoutManagerhotcermany = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerview_hotcermany = view.findViewById(R.id.recyclerview_vitrin_story_list);
        recyclerview_hotcermany.setLayoutManager(layoutManagerhotcermany);
        AdapterViewHotCermany adviewstorylist = new AdapterViewHotCermany(getContext(), storylist);
        recyclerview_hotcermany.setAdapter(adviewstorylist);

//        AdapterViewHotProduct adviewhotproduct = new AdapterViewHotProduct(getContext(),hotproductlist);
//        recyclerview_hotproduct.setAdapter(adviewhotproduct);
//        adviewhotproduct.notifyDataSetChanged();

    }

    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }

}