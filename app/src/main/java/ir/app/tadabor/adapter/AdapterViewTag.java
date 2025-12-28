package ir.app.tadabor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.General.Tag;

public class AdapterViewTag extends  RecyclerView.Adapter<AdapterViewTag.ViewHolderProductTag>
{
    private Context context;
    private ArrayList<Tag> taglist;

    public AdapterViewTag(Context context, ArrayList<Tag> taglist)
    {
        this.context = context;
        this.taglist = taglist;
    }

    @NonNull
    @Override
    public ViewHolderProductTag onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_product_tag,parent,false);
        return new ViewHolderProductTag(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderProductTag holder, int position) {
        Tag tag=taglist.get(position);
        holder.textview_name.setText(tag.getName());
    }

    @Override
    public int getItemCount() {
        return taglist.size();
    }

    public static class ViewHolderProductTag extends RecyclerView.ViewHolder
    {
        TextView textview_name;

        public ViewHolderProductTag(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_carditem_tagproduct_name);
        }
    }
}
