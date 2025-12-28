package ir.app.tadabor.program.Cermany.ui.item;

import static android.app.Activity.RESULT_OK;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSliderCermany;
import ir.app.tadabor.adapter.AdapterViewTag;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.handler.ShareHelper;
import ir.app.tadabor.handler.VideoPlayerActivity;
import ir.app.tadabor.program.Cermany.Cermany;
import ir.app.tadabor.program.Cermany.CermanyViewModel;

public class CermanyItem extends Fragment
{
    LinearLayout Back;
    int position;
    Handler handler;
    Runnable runnable;
    APICermany api=new APICermany();
    CermanyViewModel viewModel;
    CustomProgressDialog progressDialog;
    ActivityResultLauncher<Intent> launcher;


    public CermanyItem(int position)
    {
        this.position=position;
    }

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        OnBackPressedCallback callback = new OnBackPressedCallback(true)
        {
            @Override
            public void handleOnBackPressed() {
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        };

        if (getActivity() instanceof Cermany)
        {
            ((Cermany) getActivity()).hideBottomNavigationView();
        }

        requireActivity().getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    public void onDestroyView()
    {
        super.onDestroyView();
        if (getActivity() instanceof Cermany)
        {
            ((Cermany) getActivity()).showBottomNavigationView();
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_cermany_item, container, false);
    }

    @SuppressLint({"NotifyDataSetChanged", "SetTextI18n"})
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(CermanyViewModel.class);
        progressDialog = new CustomProgressDialog(view.getContext());

        Back = view.findViewById(R.id.linerlayout_cermany_cermanyitem_back);
        Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        viewModel.getLoadingdetalsState().observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading) {
                progressDialog.show();
            } else {
                progressDialog.dismiss();
            }
        });

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        boolean liked = result.getData().getBooleanExtra("liked", false);
                        viewModel.setLiked(liked);
                    }
                }
        );

        viewModel.getcermanydetals().observe(getViewLifecycleOwner(), new Observer<CermanyDetails>() {
            @Override
            public void onChanged(CermanyDetails cermanyDetails) {
                LoadUI(view,cermanyDetails);
            }
        });

        viewModel.getcermanydetails(position);
    }

    @SuppressLint({"SetJavaScriptEnabled", "SetTextI18n"})
    private void LoadUI(View view, CermanyDetails cermanydetails)
    {
        if(cermanydetails!=null)
        {
            LinearLayout RegisterLiner = view.findViewById(R.id.LinearLayout_RegisterCermanyItem);
            Button RegisterButton = view.findViewById(R.id.buttonLoginRegisterItem);

            if(cermanydetails.isRegister())
            {
                RegisterLiner.setVisibility(View.VISIBLE);
                RegisterButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        String url = cermanydetails.getRegisterLink();
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(url));
                        getContext().startActivity(intent);
                    }
                });
            }
            else
            {
                RegisterLiner.setVisibility(View.GONE);
            }

            TextView title = view.findViewById(R.id.textview_cermany_cermanyitem_title);
            title.setText(cermanydetails.getTitle());

            TextView description = view.findViewById(R.id.textview_cermany_cermanyitem_description);
            description.setText(cermanydetails.getDescription());

            LinearLayout video=view.findViewById(R.id.videoplaycemany);
            if(cermanydetails.getIDVideo()>0)
            {
                video.setVisibility(View.VISIBLE);
                video.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v)
                    {
                        if (cermanydetails.getIDVideo() > 0)
                        {
                            Intent intent = new Intent(getContext(), VideoPlayerActivity.class);
                            intent.putExtra("Media_ID", cermanydetails.getIDVideo());
                            intent.putExtra("Cermany_ID", cermanydetails.getID_Cermany());
                            intent.putExtra("position", position);
                            launcher.launch(intent);
                        }
                    }
                });
            }
            else
            {
                video.setVisibility(View.GONE);
            }


            WebView body = view.findViewById(R.id.textview_cermany_cermanyitem_body);
            body.getSettings().setJavaScriptEnabled(true);
            body.setBackgroundColor(Color.WHITE);

            String html = "<html>" +
                    "<head>" +
                    "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                    "<style>" +
                    "body {" +
                    "direction: rtl;" +
                    "text-align: justify;" +
                    "font-family: Arial, Helvetica, sans-serif;" +
                    "line-height: 1.8;" +
                    "background-color: #ffffff;" +
                    "padding: 10px;" +
                    "margin: 0;" +
                    "font-size: 10px;" +
                    "}" +
                    ".slider-container {" +
                    "text-align: center;" +
                    "padding: 10px;" +
                    "position: sticky;" +
                    "top: 0;" +
                    "background: #ffffff;" +
                    "z-index: 1000;" +
                    "border-bottom: 1px solid #ccc;" +
                    "}" +
                    ".slider-label {" +
                    "font-size: 16px;" +
                    "margin-bottom: 5px;" +
                    "display: block;" +
                    "color: #2c3e50;" +
                    "}" +
                    "input[type=range] {" +
                    "width: 100%;" +
                    "direction: ltr;" +
                    "}" +
                    ".content * {" +
                    "transition: font-size 0.2s ease-in-out;" +  // نرم شدن تغییر فونت
                    "}" +
                    "</style>" +
                    "</head>" +
                    "<body>" +
                    "<div class='slider-container'>" +
                    "<span class='slider-label'>اندازه متن</span>" +
                    "<input type='range' min='50' max='200' value='100' id='fontSlider' />" +
                    "</div>" +
                    "<div class='content'>" +
                    cermanydetails.getBody() +
                    "</div>" +
                    "<script>" +
                    "const originalFontSizes = new Map();" +
                    "const contentElements = document.querySelectorAll('.content *');" +
                    "contentElements.forEach(el => {" +
                    "const style = window.getComputedStyle(el);" +
                    "const fontSize = style.fontSize;" +
                    "if (fontSize) {" +
                    "originalFontSizes.set(el, parseFloat(fontSize));" +
                    "}" +
                    "});" +
                    "document.getElementById('fontSlider').addEventListener('input', function() {" +
                    "const scale = this.value / 100;" +
                    "originalFontSizes.forEach((size, el) => {" +
                    "el.style.fontSize = (size * scale) + 'px';" +
                    "});" +
                    "});" +
                    "</script>" +
                    "</body>" +
                    "</html>";



            body.loadDataWithBaseURL(null, html, "text/html", "utf-8", null);


            TextView countlike = view.findViewById(R.id.linerlayout_cermany_cermanyitem_CountLike);
            countlike.setText(Integer.toString(cermanydetails.getCountFavorite()));

            ImageView Save = view.findViewById(R.id.Imageview_Save_cermany);
            if(cermanydetails.isArchive())
                Save.setBackgroundResource(R.drawable.icon_archivefill);

            Save.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(cermanydetails.isArchive())
                    {
                        cermanydetails.setArchive(false);
                        Save.setBackgroundResource(R.drawable.icon_archive);

                        api.CermanySave(cermanydetails.getID(),false);
                        viewModel.SaveCermony(position,false);
                    }
                    else
                    {
                        cermanydetails.setArchive(true);
                        Save.setBackgroundResource(R.drawable.icon_archivefill);

                        api.CermanySave(cermanydetails.getID(),true);
                        viewModel.SaveCermony(position,true);
                    }
                }
            });

            ImageView Like = view.findViewById(R.id.Imageview_Like_cermany);
            if(cermanydetails.isFavorite())
                Like.setBackgroundResource(R.drawable.icon_faworitfill);

            Like.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(cermanydetails.isFavorite())
                    {
                        cermanydetails.setCountFavorite(cermanydetails.getCountFavorite()-1);

                        cermanydetails.setFavorite(false);
                        Like.setBackgroundResource(R.drawable.icon_faworit);

                        api.CermanyLike(cermanydetails.getID(),false);
                        viewModel.LikeCermony(position,false);
                    }
                    else
                    {
                        cermanydetails.setCountFavorite(cermanydetails.getCountFavorite()+1);

                        cermanydetails.setFavorite(true);
                        Like.setBackgroundResource(R.drawable.icon_faworitfill);

                        api.CermanyLike(cermanydetails.getID(),true);
                        viewModel.LikeCermony(position,true);
                    }
                    countlike.setText(Integer.toString(cermanydetails.getCountFavorite()));
                }
            });

            LinearLayout Share = view.findViewById(R.id.LinearLayout_Share_cermany);
            Share.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Share(getContext(),cermanydetails.getID_Cermany(),cermanydetails.getTitle(),cermanydetails.getBody());
                }
            });

            viewModel.getLiked().observe(getViewLifecycleOwner(), liked ->
            {
                if(liked != null && liked)
                {
                    cermanydetails.setCountFavorite(cermanydetails.getCountFavorite()-1);

                    cermanydetails.setFavorite(false);
                    Like.setBackgroundResource(R.drawable.icon_faworit);
                    viewModel.LikeCermony(position,false);
                }
                else
                {
                    cermanydetails.setCountFavorite(cermanydetails.getCountFavorite()+1);

                    cermanydetails.setFavorite(true);
                    Like.setBackgroundResource(R.drawable.icon_faworitfill);
                    viewModel.LikeCermony(position,true);
                }
                countlike.setText(Integer.toString(cermanydetails.getCountFavorite()));
            });

            TextView date = view.findViewById(R.id.textview_cermany_cermanyitem_date);
            date.setText(cermanydetails.getCermanyDate());

            RecyclerView recyclerviewtaglist = view.findViewById(R.id.recyclerview_cermany_item_taglist);
            if(cermanydetails.getTagList()!=null)
            {
                if(cermanydetails.getTagList().size()>0)
                {
                    recyclerviewtaglist.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener()
                    {
                        @Override
                        public void onGlobalLayout()
                        {
                            recyclerviewtaglist.getViewTreeObserver().removeOnGlobalLayoutListener(this);

                            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext());
                            flexboxLayoutManager.setFlexDirection(FlexDirection.ROW);
                            flexboxLayoutManager.setJustifyContent(JustifyContent.FLEX_START);

                            recyclerviewtaglist.setLayoutManager(flexboxLayoutManager);
                            //recyclerviewtaglist.setHasFixedSize(true);

                            AdapterViewTag adviewhotproducttag = new AdapterViewTag(getContext(),cermanydetails.getTagList());
                            recyclerviewtaglist.setAdapter(adviewhotproducttag);
                            adviewhotproducttag.notifyDataSetChanged();
                        }
                    });
                }
            }

            ViewPager2 viewPager = view.findViewById(R.id.viewPager_cermany_cermanyitem_slider);

            FrameLayout sliderpanel = view.findViewById(R.id.framelayout_cermany_cermanyitem_sliderpanel);
            if(cermanydetails.getSliderList()!=null)
            {
                if(cermanydetails.getSliderList().size()>0)
                {
                    AdapterImageSliderCermany adslidercermany = new AdapterImageSliderCermany(getContext(), cermanydetails.getSliderList(),1);
                    viewPager.setAdapter(adslidercermany);
                    adslidercermany.notifyDataSetChanged();

                    handler = new Handler(Looper.getMainLooper());
                    runnable = new Runnable() {
                        @Override
                        public void run() {
                            int currentItem = viewPager.getCurrentItem();
                            viewPager.setCurrentItem((currentItem + 1) % cermanydetails.getSliderList().size());
                            handler.postDelayed(this, 10000);
                        }
                    };
                    handler.postDelayed(runnable, 10000);
                }
                else
                {
                    sliderpanel.setVisibility(View.GONE);
                }
            }
            else
            {
                sliderpanel.setVisibility(View.GONE);
            }
        }
    }

    private void Share(Context context,int IDCermany, String title, String message)
    {
        String Title_Pure = android.text.Html.fromHtml(title).toString().substring(0,10);
        String Message_Pure = android.text.Html.fromHtml(message).toString().substring(0,100);

        ShareHelper shareHelper = new ShareHelper(context);
        shareHelper.share(Title_Pure, Message_Pure, shareHelper.ShareLinkCermany(IDCermany));
    }
}
