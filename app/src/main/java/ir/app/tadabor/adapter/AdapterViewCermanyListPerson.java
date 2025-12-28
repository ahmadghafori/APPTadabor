package ir.app.tadabor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Cermany.CermanyListPerson;

public class AdapterViewCermanyListPerson extends  RecyclerView.Adapter<AdapterViewCermanyListPerson.ViewHolderCermanyListPerson>
{
    private Context context;
    private ArrayList<CermanyListPerson> cermanylistperson;

    public AdapterViewCermanyListPerson(Context context, ArrayList<CermanyListPerson> cermanylistperson)
    {
        this.context = context;
        this.cermanylistperson = cermanylistperson;
    }

    @NonNull
    @Override
    public ViewHolderCermanyListPerson onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_cermany_live_item,parent,false);
        return new ViewHolderCermanyListPerson(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCermanyListPerson holder, int position) {
        CermanyListPerson cermanyperson = cermanylistperson.get(position);

        holder.DisplayeName.setText(cermanyperson.getDisplayName());
        holder.Position.setText(cermanyperson.getPosition());
        Glide.with(context).load(cermanyperson.getAvatar()).into(holder.Avatar);

        if(position==0)
        {
            holder.LayerFirst.setVisibility(View.VISIBLE);
            holder.LayerSecend.setVisibility(View.GONE);
        }
        else
        {
            holder.LayerFirst.setVisibility(View.GONE);
            holder.LayerSecend.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return cermanylistperson.size();
    }

    public static class  ViewHolderCermanyListPerson extends RecyclerView.ViewHolder
    {
        CircleImageView Avatar;
        TextView DisplayeName,Position;
        LinearLayout LayerFirst,LayerSecend;
        public ViewHolderCermanyListPerson(@NonNull View itemView)
        {
            super(itemView);

            Avatar = itemView.findViewById(R.id.imageview_carditem_cermany_item_person);
            DisplayeName = itemView.findViewById(R.id.textview_carditem_cermany_personn_name);
            Position = itemView.findViewById(R.id.textview_carditem_cermany_personn_job);
            LayerFirst = itemView.findViewById(R.id.linerlayout_carditem_cermany_live_first_person);
            LayerSecend = itemView.findViewById(R.id.linerlayout_carditem_cermany_live_secend_person);
        }
    }
}
