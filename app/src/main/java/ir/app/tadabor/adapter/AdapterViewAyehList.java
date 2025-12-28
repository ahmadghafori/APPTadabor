package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.flexbox.AlignItems;
import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexWrap;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;

import java.util.ArrayList;

import ir.app.tadabor.R;
import ir.app.tadabor.data.Tadabor.Quran.Ayeh;
import ir.app.tadabor.data.Tadabor.Quran.Sureh;

public class AdapterViewAyehList extends  RecyclerView.Adapter<AdapterViewAyehList.ViewHolderAyehList>
{
    private Context context;
    private ArrayList<Ayeh> ayehlist;
    private int selectedpositionayehBefor = -1;
    private int selectedpositionwordBefor = -1;
    private int selectedpositionayeh = -1;
    private int selectedpositionword = -1;
    private RecyclerView recyclerView;

    public AdapterViewAyehList(Context context, ArrayList<Ayeh> ayehlist,RecyclerView recyclerView)
    {
        this.context = context;
        this.ayehlist = ayehlist;
        this.recyclerView = recyclerView;
    }

    @NonNull
    @Override
    public ViewHolderAyehList onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_quran_ayeh_item,parent,false);
        return new ViewHolderAyehList(view);
    }

    public void SetSelectWord(int positionayeh,int positionword)
    {
        selectedpositionayehBefor = selectedpositionayeh;
        selectedpositionwordBefor = selectedpositionword;
        if(selectedpositionayehBefor!=-1)
        {
            notifyItemChanged(selectedpositionayehBefor);
        }

        selectedpositionayeh=positionayeh;
        selectedpositionword=positionword;

        notifyItemChanged(selectedpositionayeh);

        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(selectedpositionayeh);
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderAyehList holder, @SuppressLint("RecyclerView") int position)
    {
        Ayeh ayeh = ayehlist.get(position);

        String siyagh = ayeh.getFrom_SiyaghNumber() +" : "+ ayeh.getTo_SiyaghNumber();
        holder.Number.setText(Integer.toString(ayeh.getNumber()));

        //holder.Translate.setText(ayeh.getTranslate());

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            holder.Translate.setText(Html.fromHtml(ayeh.getTranslate(), Html.FROM_HTML_MODE_LEGACY));
        } else {
            holder.Translate.setText(Html.fromHtml(ayeh.getTranslate()));
        }


        holder.Siyagh.setText(siyagh);

        if(ayeh.isISFavourite())
            holder.Favorit.setBackground(context.getResources().getDrawable(R.drawable.icon_faworitfill));
        else
            holder.Favorit.setBackground(context.getResources().getDrawable(R.drawable.icon_faworit));

        if(ayeh.isISSave())
            holder.Archive.setBackground(context.getResources().getDrawable(R.drawable.icon_archivefill));
        else
            holder.Archive.setBackground(context.getResources().getDrawable(R.drawable.icon_archive));

        holder.Archive.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                ayeh.setISSave(!ayeh.isISSave());
                if(ayeh.isISSave())
                    holder.Archive.setBackground(context.getResources().getDrawable(R.drawable.icon_archivefill));
                else
                    holder.Archive.setBackground(context.getResources().getDrawable(R.drawable.icon_archive));
            }
        });

        holder.Favorit.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                ayeh.setISFavourite(!ayeh.isISFavourite());
                if(ayeh.isISFavourite())
                    holder.Favorit.setBackground(context.getResources().getDrawable(R.drawable.icon_faworitfill));
                else
                    holder.Favorit.setBackground(context.getResources().getDrawable(R.drawable.icon_faworit));
            }
        });


        holder.wordlist.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        //holder.wordlist.setHasFixedSize(true);


        //============================
        FlexboxLayoutManager layoutManager = new FlexboxLayoutManager(context);
        layoutManager.setFlexWrap(FlexWrap.WRAP);
        layoutManager.setFlexDirection(FlexDirection.ROW_REVERSE);
        layoutManager.setAlignItems(AlignItems.CENTER);
        layoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);

        holder.wordlist.setLayoutManager(layoutManager);

        AdapterViewWord adviewword = new AdapterViewWord(context, ayeh.getWords(), ayeh.getNumber());
        holder.wordlist.setAdapter(adviewword);
        holder.wordlist.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        holder.wordlist.post(() -> {
            int childCount = holder.wordlist.getChildCount();
            if (childCount == 0) return;

            int totalWidth = holder.wordlist.getWidth(); // عرض RecyclerView
            int currentRowWidth = 0;
            int lastRowCount = 0;
            int rowCount = 1; // حداقل یک خط داریم

            for (int i = 0; i < childCount; i++) {
                View child = holder.wordlist.getChildAt(i);
                int childWidth = child.getMeasuredWidth();

                // اگر عرض آیتم‌ها از عرض RecyclerView بیشتر شد، یعنی خط جدید شروع شده است
                if (currentRowWidth + childWidth > totalWidth) {
                    currentRowWidth = childWidth;
                    lastRowCount = 1; // این اولین آیتم خط جدید است
                    rowCount++; // تعداد کل خطوط را افزایش می‌دهیم
                } else {
                    currentRowWidth += childWidth;
                    lastRowCount++;
                }
            }

            // اگر کل متن فقط یک خط دارد، از Justify استفاده نکنیم
            if (rowCount == 1) {
                layoutManager.setJustifyContent(JustifyContent.FLEX_START);
            }
            // در غیر این صورت، اگر خط آخر کمبود آیتم دارد، آن را از Justify خارج کنیم
            else if (lastRowCount <= 6) {
                layoutManager.setJustifyContent(JustifyContent.FLEX_START);
            }
            // در حالت عادی، همه خطوط Justify باشند
            else {
                layoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);
            }
        });
        //============================


        if (position == selectedpositionayeh)
        {
            adviewword.setselectedPosition(selectedpositionword);
            adviewword.notifyItemChanged(selectedpositionword);
        }
        else
        {
            adviewword.setdeselectedPosition(selectedpositionwordBefor);
            adviewword.notifyItemChanged(selectedpositionwordBefor);
        }
    }

    private int calculateSpanCount()
    {
        int screenWidth = context.getResources().getDisplayMetrics().widthPixels;
        int itemWidth = 80;
        return Math.max(1, screenWidth / itemWidth);
    }

    @Override
    public int getItemCount() {
        return ayehlist.size();
    }

    public void addItems(ArrayList<Ayeh> newItems)
    {
        ayehlist.addAll(newItems);
        notifyDataSetChanged();
    }

    public static class  ViewHolderAyehList extends RecyclerView.ViewHolder
    {
        int CurrentPosition;
        Handler handler;
        CardView AyehCardView;
        TextView Number,Translate,Siyagh;
        ImageView Favorit,Archive,Share;
        RecyclerView wordlist;

        public ViewHolderAyehList(@NonNull View itemView)
        {
            super(itemView);

            AyehCardView = itemView.findViewById(R.id.CardView_cardview_ayeh);
            Number = itemView.findViewById(R.id.TextView_cardview_ayeh_number);
            Translate = itemView.findViewById(R.id.TextView_cardview_ayeh_translate);
            Siyagh = itemView.findViewById(R.id.TextView_cardview_ayeh_siyagh);
            Favorit = itemView.findViewById(R.id.ImageView_cardview_ayeh_favorit);
            Archive = itemView.findViewById(R.id.ImageView_cardview_ayeh_archive);
            Share = itemView.findViewById(R.id.ImageView_cardview_ayeh_share);
            wordlist = itemView.findViewById(R.id.recyclerview_word_list);

            CurrentPosition=0;
            handler=new Handler();
        }
    }
}
