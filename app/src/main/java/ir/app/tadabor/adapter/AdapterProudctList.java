package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.Shops.Product;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterProudctList extends RecyclerView.Adapter<AdapterProudctList.ProductViewHolder>
{
    private Context context;
    private ArrayList<Product> productlist;

    private int Type;

    public AdapterProudctList(Context context, ArrayList<Product>  productlist) {
        this.context=context;
        this.productlist = productlist;
        this.Type=0;
    }

    public AdapterProudctList(Context context, ArrayList<Product>  productlist, int Type) {
        this.context=context;
        this.productlist = productlist;
        this.Type=Type;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cardview_shops_product, parent, false);
        return new ProductViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position)
    {
        Product slide = productlist.get(position);

        if(Type==1)
        {
            float corners = context.getResources().getDimension(R.dimen.border_corners_news);
            Glide.with(context).load(slide.getImage()).apply(new RequestOptions()
                            .transform(new CenterCrop(), new RoundedCornersTransformation((int) corners, 1)))
                    .into(holder.image);
        }
        else
        {
            Glide.with(context).load(slide.getImage()).into(holder.image);
        }

        holder.name.setText(slide.getName());
        holder.price.setText(Float.toString(slide.getPrice()));
        holder.discount.setText(Float.toString(slide.getDiscount()));
    }

    @Override
    public int getItemCount() {
        return productlist.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView price,discount,name;

        public ProductViewHolder(View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.ImageView_Rowproduct_Product);
            price = itemView.findViewById(R.id.TextView_Rowproduct_ProductPrice);
            discount = itemView.findViewById(R.id.TextView_Rowproduct_ProductDiscount);
            name = itemView.findViewById(R.id.TextView_Rowproduct_ProductName);
        }
    }
}
