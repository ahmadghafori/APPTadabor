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
import ir.app.tadabor.data.Shops.ProductGroup;

public class AdapterViewShopProductGroup extends  RecyclerView.Adapter<AdapterViewShopProductGroup.ViewHoldermedaiperson>
{
    private Context context;
    private ArrayList<ProductGroup> grouplist;

    public AdapterViewShopProductGroup(Context context, ArrayList<ProductGroup> grouplist)
    {
        this.context = context;
        this.grouplist = grouplist;
    }

    @NonNull
    @Override
    public ViewHoldermedaiperson onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_shop_productgroup,parent,false);
        return new ViewHoldermedaiperson(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHoldermedaiperson holder, int position) {
        ProductGroup group=grouplist.get(position);

        holder.textview_name.setText(group.getName());
        Glide.with(context).load(group.getImage()).into(holder.avatar);
    }

    @Override
    public int getItemCount() {
        return grouplist.size();
    }

    public static class ViewHoldermedaiperson extends RecyclerView.ViewHolder
    {
        TextView textview_name;
        CircleImageView avatar;

        public ViewHoldermedaiperson(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_shop_productgroup_name);
            avatar = itemView.findViewById(R.id.imageview_carditem_shop_productgroup_Image);
        }
    }
}
