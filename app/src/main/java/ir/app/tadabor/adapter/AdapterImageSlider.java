package ir.app.tadabor.adapter;

import android.content.Context;
import android.transition.Slide;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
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

public class AdapterImageSlider extends RecyclerView.Adapter<AdapterImageSlider.SliderViewHolder>
{
    private Context context;
    private ArrayList<Slider> sliderlist = new ArrayList<>();
    private OnItemClickListener listener;
    private int Type;

    public AdapterImageSlider(Context context, ArrayList<Slider>  sliderlist) {
        this.context=context;
        this.sliderlist = sliderlist;
        this.Type=0;
    }

    public AdapterImageSlider(Context context, ArrayList<Slider>  sliderlist, int Type) {
        this.context=context;
        this.sliderlist = sliderlist;
        this.Type=Type;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.slider_card, parent, false);
        return new SliderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position)
    {
        Slider slide = sliderlist.get(position);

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

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(sliderlist.get(position).getID()+1);
            }
        });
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

    public interface OnItemClickListener {
        void onItemClick(int ID);
    }
}
