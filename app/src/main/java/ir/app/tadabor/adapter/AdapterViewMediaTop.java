package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.interfaceitem.OnMediaPlayRequest;
import ir.app.tadabor.program.Media.ui.music.MediaMusicFragment;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterViewMediaTop extends  RecyclerView.Adapter<AdapterViewMediaTop.ViewHoldermedaitop>
{
    private Context context;
    private ArrayList<Media> medialist;
    private OnMediaPlayRequest callback;

    public AdapterViewMediaTop(Context context, ArrayList<Media> medialist,OnMediaPlayRequest callback)
    {
        this.context = context;
        this.medialist = medialist;
        this.callback = callback;
    }

    @NonNull
    @Override
    public ViewHoldermedaitop onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_media_topmedia,parent,false);
        return new ViewHoldermedaitop(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHoldermedaitop holder, @SuppressLint("RecyclerView") int position) {
        Media media=medialist.get(position);

        holder.textview_titel.setText(media.getName());
        holder.textview_name.setText(media.getSinger());

        float corners =  context.getResources().getDimension(R.dimen.border_corners_news);
        Glide.with(context).load(media.getAvatar()).apply(new RequestOptions()
                        .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1)))
                .into(holder.avatar);


        if(media.isISVideo())
            holder.type.setBackground(context.getResources().getDrawable(R.drawable.icon_video_media));
        else
            holder.type.setBackground(context.getResources().getDrawable(R.drawable.icon_music_media));

        holder.avatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                callback.LoadFragmentMusic(media,position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return medialist.size();
    }

    public static class ViewHoldermedaitop extends RecyclerView.ViewHolder
    {
        TextView textview_name,textview_titel;
        ImageView avatar,type,play;

        public ViewHoldermedaitop(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_carditem_top_name);
            textview_titel = itemView.findViewById(R.id.textview_carditem_top_titel);
            avatar = itemView.findViewById(R.id.imageview_carditem_media_top_image);
            type = itemView.findViewById(R.id.imageview_carditem_media_top_type);
            play = itemView.findViewById(R.id.imageview_carditem_media_top_play);
        }
    }
}
