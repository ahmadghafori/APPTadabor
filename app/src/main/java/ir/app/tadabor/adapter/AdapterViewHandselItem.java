package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.General.Tag;
import ir.app.tadabor.data.Handsel.Handsel;
import ir.app.tadabor.interfaceitem.OnItemClick;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterViewHandselItem extends  RecyclerView.Adapter<AdapterViewHandselItem.ViewHolderHandselItem>
{
    private Context context;
    private ArrayList<Handsel> handsellist;
    private OnItemClick clickitem;

    public AdapterViewHandselItem(Context context, ArrayList<Handsel> handsellist, OnItemClick clickitem)
    {
        this.context = context;
        this.handsellist = handsellist;
        this.clickitem = clickitem;
    }

    @NonNull
    @Override
    public ViewHolderHandselItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_handsel_item,parent,false);
        return new ViewHolderHandselItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderHandselItem holder, @SuppressLint("RecyclerView") int position) {
        Handsel handsel=handsellist.get(position);

        float corners =  8;

        Glide.with(context).load(handsel.getAvatar()).apply(new RequestOptions()
            .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1)))
            .placeholder(R.drawable.image_logo).diskCacheStrategy(DiskCacheStrategy.ALL).into(holder.imageview_handsel);

        holder.textview_handsel.setText(handsel.getName());

        holder.linearLayout_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clickitem.onItemClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return handsellist.size();
    }

    public static class ViewHolderHandselItem extends RecyclerView.ViewHolder
    {
        TextView textview_handsel;
        ImageView imageview_handsel;
        LinearLayout linearLayout_item;

        public ViewHolderHandselItem(@NonNull View itemView)
        {
            super(itemView);
            textview_handsel = itemView.findViewById(R.id.textview_carditem_handsel_itemtext);
            imageview_handsel = itemView.findViewById(R.id.imageview_carditem_handsel_itemimage);
            linearLayout_item = itemView.findViewById(R.id.HandselItemCard_row);
        }
    }
}
