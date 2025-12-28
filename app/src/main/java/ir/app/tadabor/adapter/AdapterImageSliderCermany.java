package ir.app.tadabor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.Cermany.CermanySlider;
import ir.app.tadabor.data.General.Slider;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterImageSliderCermany extends RecyclerView.Adapter<AdapterImageSliderCermany.SliderViewHolder>
{
    private Context context;
    private ArrayList<CermanySlider> sliderlist;

    private int Type;

    public AdapterImageSliderCermany(Context context, ArrayList<CermanySlider>  sliderlist) {
        this.context=context;
        this.sliderlist = sliderlist;
        this.Type=0;
    }

    public AdapterImageSliderCermany(Context context, ArrayList<CermanySlider>  sliderlist, int Type) {
        this.context=context;
        this.sliderlist = sliderlist;
        this.Type=Type;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        int viewcard = R.layout.slider_card_cermany;
        switch (Type)
        {
            case 0:
                viewcard = R.layout.slider_card_cermany;
                break;
            case 1:
                viewcard = R.layout.slider_card_cermany_item;
                break;
        }
        View view = LayoutInflater.from(parent.getContext()).inflate(viewcard, parent, false);
        return new SliderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position)
    {
        CermanySlider slide = sliderlist.get(position);

        if(Type==1)
        {
            float corners = context.getResources().getDimension(R.dimen.border_corners_news);
            Glide.with(context).load(slide.getImage()).apply(new RequestOptions()
                .transform(new CenterCrop(), new RoundedCornersTransformation((int) corners, 1))
                .placeholder(R.drawable.image_logo).diskCacheStrategy(DiskCacheStrategy.ALL)).into(holder.image);
        }
        else
        {
            Glide.with(context).load(slide.getImage()).placeholder(R.drawable.image_logo)
                    .diskCacheStrategy(DiskCacheStrategy.ALL).into(holder.image);
        }

        holder.title.setText(slide.getTitle());
        holder.description.setText(slide.getDescription());
    }

    @Override
    public int getItemCount() {
        return sliderlist.size();
    }

    public static class SliderViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title,description;

        public SliderViewHolder(View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imageview_slider_card_image);
            title = itemView.findViewById(R.id.textview_slider_card_title);
            description = itemView.findViewById(R.id.textview_slider_card_description);
        }
    }
}
