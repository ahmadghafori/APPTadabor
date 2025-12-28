package ir.app.tadabor.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.General.Tag;
import ir.app.tadabor.data.Tadabor.Quran.Word;

public class AdapterViewWord extends  RecyclerView.Adapter<AdapterViewWord.ViewHolderWord>
{
    private Context context;
    private ArrayList<Word> wordlist;
    private int AyehNumber=0;
    private int selectedPosition = -1;

    public void setselectedPosition(int position)
    {
        selectedPosition = position;
        notifyItemChanged(selectedPosition);
    }

    public void setdeselectedPosition(int position)
    {
        selectedPosition = -1;
        notifyItemChanged(position);
    }

    public AdapterViewWord(Context context, ArrayList<Word> wordlist)
    {
        this.context = context;
        this.wordlist = wordlist;
    }

    public AdapterViewWord(Context context, ArrayList<Word> wordlist,int AyehNumber)
    {
        this.context = context;
        this.wordlist = wordlist;
        this.AyehNumber = AyehNumber;
    }

    @NonNull
    @Override
    public ViewHolderWord onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_quran_word_item,parent,false);
        return new ViewHolderWord(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderWord holder, int position)
    {
        int selectedColor = ContextCompat.getColor(context, R.color.blue);
        int defaultColor = ContextCompat.getColor(context, R.color.black);

        Word word=wordlist.get(position);

        if (position == selectedPosition)
            holder.textview_word.setTextColor(selectedColor);
        else
            holder.textview_word.setTextColor(defaultColor);

        holder.textview_word.setText(word.getKey());

        if(AyehNumber>0) {
            if (wordlist.size() == position + 1) {
                holder.layout_panelnumber.setVisibility(View.VISIBLE);
                holder.textview_number.setText(Integer.toString(AyehNumber));
            } else {
                holder.layout_panelnumber.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() {
        return wordlist.size();
    }

    public static class ViewHolderWord extends RecyclerView.ViewHolder
    {
        TextView textview_word,textview_number;
        LinearLayout layout_panelnumber;

        public ViewHolderWord(@NonNull View itemView)
        {
            super(itemView);
            textview_word = itemView.findViewById(R.id.TextView_cardview_word_key);
            textview_number = itemView.findViewById(R.id.TextView_cardview_ayeh_number);
            layout_panelnumber = itemView.findViewById(R.id.TextView_cardview_ayehnumberfill);
        }
    }
}
