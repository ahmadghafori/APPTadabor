package ir.app.tadabor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Media.Radio;

public class AdapterViewMediaRadio extends  RecyclerView.Adapter<AdapterViewMediaRadio.ViewHoldermedairadio>
{
    private Context context;
    private ArrayList<Radio> radiolist;

    public AdapterViewMediaRadio(Context context, ArrayList<Radio> radiolist)
    {
        this.context = context;
        this.radiolist = radiolist;
    }

    @NonNull
    @Override
    public ViewHoldermedairadio onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_media_radio,parent,false);
        return new ViewHoldermedairadio(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHoldermedairadio holder, int position) {
        Radio radio=radiolist.get(position);

        holder.textview_name.setText(radio.getName());
        Glide.with(context).load(radio.getAvatar()).into(holder.avatar);
    }

    @Override
    public int getItemCount() {
        return radiolist.size();
    }

    public static class ViewHoldermedairadio extends RecyclerView.ViewHolder
    {
        TextView textview_name;
        CircleImageView avatar;

        public ViewHoldermedairadio(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_carditem_radio_name);
            avatar = itemView.findViewById(R.id.imageview_carditem_media_radio_Image);
        }
    }
}
