package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.Tadabor.Quran.Sureh;
import ir.app.tadabor.interfaceitem.OnItemClick;

public class AdapterViewQuranList extends  RecyclerView.Adapter<AdapterViewQuranList.ViewHolderSurehList>
{
    private Context context;
    private ArrayList<Sureh> surehlist;
    private OnItemClick listener;

    public AdapterViewQuranList(Context context, ArrayList<Sureh> surehlist, OnItemClick listener)
    {
        this.context = context;
        this.surehlist = surehlist;
        this.listener=listener;
    }

    @NonNull
    @Override
    public ViewHolderSurehList onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_quran_sureh_item,parent,false);
        return new ViewHolderSurehList(view);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderSurehList holder, @SuppressLint("RecyclerView") int position) {
        Sureh sureh = surehlist.get(position);

        holder.Number.setText(Integer.toString(sureh.getNumber()));
        holder.English.setText(sureh.getEnglish_Name());
        holder.Finglish.setText(sureh.getFinglish_Name());
        holder.Arabic.setText(sureh.getArabic_Name());
        holder.Type.setText(sureh.getLoc() == null ? "" : sureh.getLoc().getPersian_Name());
        holder.CountSureh.setText(Integer.toString(sureh.getAyeh_Count()));

        if(sureh.isISseen())
            holder.Seen.setVisibility(View.VISIBLE);
        else
            holder.Seen.setVisibility(View.GONE);

        holder.QuranCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return surehlist.size();
    }

    public static class  ViewHolderSurehList extends RecyclerView.ViewHolder
    {
        int CurrentPosition;
        Handler handler;
        CardView QuranCardView;
        TextView Number,Finglish,English,Arabic,Type,CountSureh;
        ImageView Seen;

        public ViewHolderSurehList(@NonNull View itemView)
        {
            super(itemView);

            QuranCardView = itemView.findViewById(R.id.CardView_cardview_sureh);
            Number = itemView.findViewById(R.id.TextView_cardview_sureh_number);
            Finglish = itemView.findViewById(R.id.TextView_cardview_sureh_finglish);
            English = itemView.findViewById(R.id.Textview_cardview_sureh_english);
            Arabic = itemView.findViewById(R.id.TextView_cardview_sureh_arabic);
            Type = itemView.findViewById(R.id.TextView_cardview_sureh_type);
            CountSureh = itemView.findViewById(R.id.TextView_cardview_sureh_countayeh);
            Seen = itemView.findViewById(R.id.Imageview_cardview_sureh_seen);

            CurrentPosition=0;
            handler=new Handler();
        }
    }
}
