package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.MainActivityViewModel;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Cermany.HotCermany;
import ir.app.tadabor.data.Cermany.Story;
import ir.app.tadabor.handler.ASIImage;
import ir.app.tadabor.handler.ImageLoader;
import ir.app.tadabor.program.Story.ShowStroy;
import ir.app.tadabor.program.Tadabor.Quran.Quran;

public class AdapterViewHotCermany extends  RecyclerView.Adapter<AdapterViewHotCermany.ViewHolderHotCermany>
{
    private Context context;
    private ArrayList<HotCermany> hotcermanylist;

    public AdapterViewHotCermany(Context context,ArrayList<HotCermany> hotcermanylist)
    {
        this.context = context;
        this.hotcermanylist = hotcermanylist;
    }

    @NonNull
    @Override
    public ViewHolderHotCermany onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_cermany_story,parent,false);
        return new ViewHolderHotCermany(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderHotCermany holder, @SuppressLint("RecyclerView") int position)
    {
        HotCermany cermany=hotcermanylist.get(position);
        holder.CermantName.setText(cermany.getName());

        ImageLoader imageLoader=new ImageLoader();
        imageLoader.loadImageAsync(cermany.getIDAvatar(), context.getApplicationContext(), holder.CermanyAvatar,true);

        if(cermany.isSeen())
            holder.RingStory.setBackgroundResource(R.drawable.item_story_seen);
        else
            holder.RingStory.setBackgroundResource(R.drawable.item_story);

        holder.HotCermany.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void onClick(View v) {
                ArrayList<Story> story = cermany.getStoryList();

                Intent intent = new Intent(v.getContext(), ShowStroy.class);
                intent.putExtra("storylist", story);
                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return hotcermanylist.size();
    }

    public static class  ViewHolderHotCermany extends RecyclerView.ViewHolder
    {
        CardView HotCermany;
        CircleImageView CermanyAvatar;
        TextView CermantName;
        View RingStory;
        public ViewHolderHotCermany(@NonNull View itemView)
        {
            super(itemView);
            HotCermany = itemView.findViewById(R.id.HotCermanyCard);
            CermanyAvatar = itemView.findViewById(R.id.imageview_carditem_cermany_storyimage);
            CermantName = itemView.findViewById(R.id.textview_carditem_cermany_storyname);
            RingStory = itemView.findViewById(R.id.view_ringstory);
        }
    }
}
