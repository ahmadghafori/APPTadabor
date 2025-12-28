package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.Product.HotProduct;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterViewHotProduct extends  RecyclerView.Adapter<AdapterViewHotProduct.ViewHolderHotProduct>
{
    private Context context;
    private ArrayList<HotProduct> hotproductlist;

    public AdapterViewHotProduct(Context context, ArrayList<HotProduct> hotproductlist)
    {
        this.context = context;
        this.hotproductlist = hotproductlist;
    }

    @NonNull
    @Override
    public ViewHolderHotProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_product_top,parent,false);
        return new ViewHolderHotProduct(view);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderHotProduct holder, int position) {
        HotProduct product=hotproductlist.get(position);

        holder.recyclerview_taglist.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        //holder.recyclerview_taglist.setHasFixedSize(true);

        AdapterViewTag adviewhotproducttag = new AdapterViewTag(context,product.gettaglist());
        holder.recyclerview_taglist.setAdapter(adviewhotproducttag);
        adviewhotproducttag.notifyDataSetChanged();

        float corners =  context.getResources().getDimension(R.dimen.border_corners_news);
        Glide.with(context).load(product.getImage()).apply(new RequestOptions()
            .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1)))
                .into(holder.image_product);


    }

    @Override
    public int getItemCount() {
        return hotproductlist.size();
    }

    public static class ViewHolderHotProduct extends RecyclerView.ViewHolder
    {
        ImageView image_product;
        RecyclerView recyclerview_taglist;

        public ViewHolderHotProduct(@NonNull View itemView)
        {
            super(itemView);
            image_product = itemView.findViewById(R.id.imageview_carditem_product_image);
            recyclerview_taglist = itemView.findViewById(R.id.recyclerview_carditem_product_tag);
        }
    }
}
