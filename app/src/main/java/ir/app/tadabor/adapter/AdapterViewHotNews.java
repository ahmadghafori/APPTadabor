package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.News.HotNews;
import ir.app.tadabor.interfaceitem.OnItemClickNews;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterViewHotNews extends  RecyclerView.Adapter<AdapterViewHotNews.ViewHolderHotNews>
{
    private Context context;
    private ArrayList<HotNews> hotnewslist;
    private OnItemClickNews listener;

    public AdapterViewHotNews(Context context, ArrayList<HotNews> hotnewslist, OnItemClickNews listener)
    {
        this.context = context;
        this.hotnewslist = hotnewslist;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderHotNews onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_news_top,parent,false);
        return new ViewHolderHotNews(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderHotNews holder, @SuppressLint("RecyclerView") int position)
    {
        HotNews news=hotnewslist.get(position);
        float corners =  context.getResources().getDimension(R.dimen.border_corners_news);

        Glide.with(context).load(news.getImage()).apply(new RequestOptions()
            .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1)))
                .into(holder.image_cermany);

        if(news.isCommingsoon()) holder.layer_commingsoon.setVisibility(View.VISIBLE);
        else holder.layer_commingsoon.setVisibility(View.GONE);

        holder.title.setText(news.getTitle());
        holder.date.setText(Long.toString(news.getDate()));

        holder.name_cermany.setText(news.getGroupName());
        Glide.with(context).load(news.getCermany_Avatar()).into(holder.avatar_cermany);

        holder.item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               listener.onItemClick(hotnewslist.get(position));
            }
        });


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            holder.description.setText(Html.fromHtml(news.getDescription(), Html.FROM_HTML_MODE_LEGACY));
        } else {
            holder.description.setText(Html.fromHtml(news.getDescription()));
        }
    }

    @Override
    public int getItemCount() {
        return hotnewslist.size();
    }

    public static class ViewHolderHotNews extends RecyclerView.ViewHolder
    {
        ImageView image_cermany;
        LinearLayout layer_commingsoon;
        TextView title;
        TextView date;
        TextView description;
        TextView name_cermany;
        CircleImageView avatar_cermany;
        LinearLayout item;

        public ViewHolderHotNews(@NonNull View itemView)
        {
            super(itemView);
            image_cermany = itemView.findViewById(R.id.imageview_carditem_news_image);
            layer_commingsoon = itemView.findViewById(R.id.linerlayout_carditem_news_commingsoon);
            title = itemView.findViewById(R.id.textview_carditem_news_name);
            date = itemView.findViewById(R.id.textview_carditem_news_date);
            description = itemView.findViewById(R.id.textview_carditem_news_des);
            name_cermany = itemView.findViewById(R.id.textview_carditem_news_cermanyname);
            avatar_cermany = itemView.findViewById(R.id.imageview_carditem_news_cermany);
            item = itemView.findViewById(R.id.LinearLayout_newsitem);
        }
    }
}
