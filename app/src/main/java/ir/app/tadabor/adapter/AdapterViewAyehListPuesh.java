package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import ir.app.tadabor.data.Book.Reservation;
import ir.app.tadabor.data.Book.Sentences;
import ir.app.tadabor.data.Tadabor.Quran.Ayeh;

public class AdapterViewAyehListPuesh extends  RecyclerView.Adapter<AdapterViewAyehListPuesh.ViewHolderAyehList>
{
    private Context context;
    private ArrayList<Sentences> ayehlist;

    public AdapterViewAyehListPuesh(Context context, ArrayList<Sentences> ayehlist)
    {
        this.context = context;
        this.ayehlist = ayehlist;
    }

    @NonNull
    @Override
    public ViewHolderAyehList onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_quran_ayeh_item_noinfo,parent,false);
        return new ViewHolderAyehList(view);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderAyehList holder, @SuppressLint("RecyclerView") int position)
    {
        Sentences ayeh = ayehlist.get(position);

        if(ayeh.getTranslateDocumnt()!=null)
        {
            holder.Translate.setText(ayeh.getTranslateDocumnt().toString());
            holder.PanelTranslate.setVisibility(View.VISIBLE);
        }
        else
        {
            holder.PanelTranslate.setVisibility(View.GONE);
        }

        if(ayeh.getIdseason()==0 && ayeh.getId()==1)
        {
            holder.AyehPanel.setVisibility(View.GONE);
            holder.SurehName.setVisibility(View.VISIBLE);

            holder.TxtSurehName.setText(ayeh.getseasonName());
        }
        else {
            holder.AyehPanel.setVisibility(View.VISIBLE);
            holder.SurehName.setVisibility(View.GONE);

            if (ayeh.getWordList().size() > 0) {
                holder.wordRecyclerView.setVisibility(View.VISIBLE);
                holder.Ayeh.setVisibility(View.GONE);

                FlexboxLayoutManager layoutManager = new FlexboxLayoutManager(context);
                layoutManager.setFlexDirection(FlexDirection.ROW_REVERSE);
                layoutManager.setFlexWrap(FlexWrap.WRAP);
                layoutManager.setAlignItems(AlignItems.CENTER);
                layoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);

                holder.wordRecyclerView.setLayoutManager(layoutManager);

                AdapterViewWord adviewword = new AdapterViewWord(context, ayeh.getWordList(), ayeh.getIndex());
                holder.wordRecyclerView.setAdapter(adviewword);

                holder.wordRecyclerView.post(() -> {
                    int childCount = holder.wordRecyclerView.getChildCount();
                    if (childCount == 0) return;

                    int totalWidth = holder.wordRecyclerView.getWidth(); // عرض RecyclerView
                    int currentRowWidth = 0;
                    int lastRowCount = 0;
                    int rowCount = 1; // حداقل یک خط داریم

                    for (int i = 0; i < childCount; i++) {
                        View child = holder.wordRecyclerView.getChildAt(i);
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
            } else {
                holder.wordRecyclerView.setVisibility(View.GONE);
                holder.Ayeh.setVisibility(View.VISIBLE);
                holder.Ayeh.setText(ayeh.getDocument());
            }
        }

    }

    @Override
    public int getItemCount() {
        return ayehlist.size();
    }

    public static class  ViewHolderAyehList extends RecyclerView.ViewHolder
    {
        int CurrentPosition;
        Handler handler;
        CardView AyehCardView;
        TextView Number,Ayeh,Translate;
        LinearLayout FillNumber,PanelTranslate;
        RecyclerView wordRecyclerView;

        LinearLayout AyehPanel,SurehName;
        TextView TxtSurehName;

        public ViewHolderAyehList(@NonNull View itemView)
        {
            super(itemView);

            AyehCardView = itemView.findViewById(R.id.CardView_cardview_ayeh);
            //Number = itemView.findViewById(R.id.TextView_cardview_ayeh_number);

            Ayeh = itemView.findViewById(R.id.TextView_cardview_ayehpuesh);
            Translate = itemView.findViewById(R.id.TextView_cardview_ayeh_translate);

            //FillNumber = itemView.findViewById(R.id.TextView_cardview_ayehnumberfill);

            PanelTranslate = itemView.findViewById(R.id.LinearLayout_cardview_ayeh_translate);

            wordRecyclerView = itemView.findViewById(R.id.recyclerview_word_list);

            AyehPanel = itemView.findViewById(R.id.LinearLayout_cardview_ayeh_sure);
            SurehName = itemView.findViewById(R.id.LinearLayout_cardview_ayeh_surehpanel);
            TxtSurehName = itemView.findViewById(R.id.TextView_cardview_ayeh_surehname);

            CurrentPosition=0;
            handler=new Handler();
        }
    }
}
