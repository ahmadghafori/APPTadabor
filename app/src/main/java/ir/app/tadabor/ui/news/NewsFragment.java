package ir.app.tadabor.ui.news;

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
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.MainActivity;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSliderCermany;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.data.News.HotNews;
import ir.app.tadabor.handler.ShareHelper;
import ir.app.tadabor.program.Cermany.Cermany;
import ir.app.tadabor.program.Cermany.CermanyViewModel;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class NewsFragment extends Fragment
{
    LinearLayout Back;
    int position;
    Handler handler;
    Runnable runnable;
    CustomProgressDialog progressDialog;
    ActivityResultLauncher<Intent> launcher;
    HotNews news;


    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        news = (HotNews) getArguments().getSerializable("news");

        OnBackPressedCallback callback = new OnBackPressedCallback(true)
        {
            @Override
            public void handleOnBackPressed() {
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        };

        if (getActivity() instanceof MainActivity)
        {
            ((MainActivity) getActivity()).hideBottomNavigationView();
        }

        requireActivity().getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    public void onDestroyView()
    {
        super.onDestroyView();
        if (getActivity() instanceof MainActivity)
        {
            ((MainActivity) getActivity()).showBottomNavigationView();
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_news_item, container, false);
    }

    @SuppressLint({"NotifyDataSetChanged", "SetTextI18n"})
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        progressDialog = new CustomProgressDialog(view.getContext());

        Back = view.findViewById(R.id.linerlayout_cermany_cermanyitem_back);
        Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        LoadUI(view,news);
    }

    @SuppressLint({"SetJavaScriptEnabled", "SetTextI18n"})
    private void LoadUI(View view, HotNews newsitem)
    {
        if(newsitem!=null)
        {
            TextView title = view.findViewById(R.id.textview_cermany_cermanyitem_title);
            title.setText(newsitem.getTitle());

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
                    newsitem.getDescription() +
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


            //TextView countlike = view.findViewById(R.id.linerlayout_cermany_cermanyitem_CountLike);
            //countlike.setText(Integer.toString(cermanydetails.getCountFavorite()));

            /*ImageView Save = view.findViewById(R.id.Imageview_Save_cermany);
            if(cermanydetails.isArchive())
                Save.setBackgroundResource(R.drawable.icon_archivefill);

            Save.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(cermanydetails.isArchive())
                    {
                        cermanydetails.setArchive(false);
                        Save.setBackgroundResource(R.drawable.icon_archive);

                    }
                    else
                    {
                        cermanydetails.setArchive(true);
                        Save.setBackgroundResource(R.drawable.icon_archivefill);
                    }
                }
            });*/

            /*ImageView Like = view.findViewById(R.id.Imageview_Like_cermany);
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

                    }
                    else
                    {
                        cermanydetails.setCountFavorite(cermanydetails.getCountFavorite()+1);

                        cermanydetails.setFavorite(true);
                        Like.setBackgroundResource(R.drawable.icon_faworitfill);
                    }
                    countlike.setText(Integer.toString(cermanydetails.getCountFavorite()));
                }
            });*/

            /*LinearLayout Share = view.findViewById(R.id.LinearLayout_Share_cermany);
            Share.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Share(getContext(),cermanydetails.getID_Cermany(),cermanydetails.getTitle(),cermanydetails.getBody());
                }
            });*/

            TextView date = view.findViewById(R.id.textview_cermany_cermanyitem_date);
            date.setText(Long.toString(newsitem.getDate()));

            ImageView poster = view.findViewById(R.id.imageview_poster_news);
            float corners =  getContext().getResources().getDimension(R.dimen.border_corners_news);
            Glide.with(getContext()).load(newsitem.getImage()).apply(new RequestOptions()
                    .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1))).into(poster);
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
