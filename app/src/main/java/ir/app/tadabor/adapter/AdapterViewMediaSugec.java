package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.data.Tadabor.Quran.Audio;
import ir.app.tadabor.handler.PlayAduioWordByWord;
import ir.app.tadabor.handler.PlayerAudio;
import ir.app.tadabor.interfaceitem.OnMediaPlayRequest;
import ir.app.tadabor.viewdesine.MusicTimelineView;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterViewMediaSugec extends RecyclerView.Adapter<AdapterViewMediaSugec.ViewHoldermedaisugec>
{
    private Context context;
    private ArrayList<Media> medialist;
    private PlayerAudio audioword;
    private RecyclerView.ViewHolder previousHolder;
    private int previousPosition = -1;
    private OnMediaPlayRequest callback;

    public AdapterViewMediaSugec(Context context, ArrayList<Media> medialist,OnMediaPlayRequest callback)
    {
        this.context = context;
        this.medialist = medialist;
        this.callback = callback;
    }

    @NonNull
    @Override
    public ViewHoldermedaisugec onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_media_sgec,parent,false);
        return new ViewHoldermedaisugec(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHoldermedaisugec holder, @SuppressLint("RecyclerView") int position)
    {
        Media media=medialist.get(position);

        holder.textview_titel.setText(media.getName());
        holder.textview_name.setText(media.getSinger());

        float corners =  context.getResources().getDimension(R.dimen.border_corners_news);
        Glide.with(context).load(media.getAvatar()).apply(new RequestOptions()
                .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1))).into(holder.avatar);

        int playicon = R.drawable.icon_stop_media;
        int puseicon = R.drawable.icon_play_media;

        holder.avatar.setOnClickListener(new View.OnClickListener()
        {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View v)
            {
                callback.onPlay(media, holder.seek, holder.playaduio, position,null);
            }
        });
    }

    @Override
    public int getItemCount() {
        return medialist.size();
    }

    public static class ViewHoldermedaisugec extends RecyclerView.ViewHolder
    {
        TextView textview_name,textview_titel;
        ImageView avatar;
        ImageView playaduio;
        MusicTimelineView seek;

        public ViewHoldermedaisugec(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_mdeia_card_sgec_name);
            textview_titel = itemView.findViewById(R.id.textview_mdeia_card_sgec_singer);
            avatar = itemView.findViewById(R.id.imageview_mdeia_card_sgec_image);
            playaduio = itemView.findViewById(R.id.imageview_mdeia_card_sgec_play);
            seek = itemView.findViewById(R.id.musicTimeline);
        }
    }
}
