package ir.app.tadabor.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.General.Tag;

public class AdapterViewDotSlider extends  RecyclerView.Adapter<AdapterViewDotSlider.ViewHolderProductTag>
{
    private Context context;
    private Integer SliderSize;
    public AdapterViewDotSlider(Context context,Integer SliderSize)
    {
        this.context = context;
        this.SliderSize = SliderSize;
    }

    @NonNull
    @Override
    public ViewHolderProductTag onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.slider_card_pointer,parent,false);
        return new ViewHolderProductTag(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderProductTag holder, int position) {
    }

    @Override
    public int getItemCount() {return SliderSize;}

    public static class ViewHolderProductTag extends RecyclerView.ViewHolder
    {
        public ViewHolderProductTag(@NonNull View itemView)
        {
            super(itemView);
        }
    }
}
