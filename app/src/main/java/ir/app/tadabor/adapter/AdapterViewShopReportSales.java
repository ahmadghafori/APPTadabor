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

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Shops.ReportSales;

public class AdapterViewShopReportSales extends  RecyclerView.Adapter<AdapterViewShopReportSales.ViewHolderreportsales>
{
    private Context context;
    private ArrayList<ReportSales> saleslist;

    public AdapterViewShopReportSales(Context context, ArrayList<ReportSales> saleslist)
    {
        this.context = context;
        this.saleslist = saleslist;
    }

    @NonNull
    @Override
    public ViewHolderreportsales onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_shops_paymentreport,parent,false);
        return new ViewHolderreportsales(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderreportsales holder, int position) {
        ReportSales sales=saleslist.get(position);


        if(sales.isRecive())
        {
            holder.imageView_status.setBackground(context.getResources().getDrawable(R.drawable.icon_resive_shop));
            holder.textview_title.setText("محصول تحویل داده شد");
            holder.textview_des.setText("امید وارم از خرید خود رازی بوده باشید");
            holder.textview_count.setText(Integer.toString(sales.getCount()));
            holder.textview_price.setText(Float.toString(sales.getPrice()));
            holder.textview_date.setText(sales.getDateTime());
        }
        else if(sales.isSend())
        {
            holder.imageView_status.setBackground(context.getResources().getDrawable(R.drawable.icon_send_shop));
            holder.textview_title.setText("سفارشات شما ارسال شد");
            holder.textview_des.setText("سفارشات شما به اداره پست تحویل داده شد است");
            holder.textview_count.setText(Integer.toString(sales.getCount()));
            holder.textview_price.setText(Float.toString(sales.getPrice()));
            holder.textview_date.setText(sales.getDateTime());
        }
        else
        {
            holder.imageView_status.setBackground(context.getResources().getDrawable(R.drawable.icon_shopdelivrywait));
            holder.textview_title.setText("خرید شما در انتظار تایید است");
            holder.textview_des.setText("پرداخت شما با موفقیت انجام شده است و ما در حال آماده سازی سفارشات شما هستیم");
            holder.textview_count.setText(Integer.toString(sales.getCount()));
            holder.textview_price.setText(Float.toString(sales.getPrice()));
            holder.textview_date.setText(sales.getDateTime());
        }


    }

    @Override
    public int getItemCount() {
        return saleslist.size();
    }

    public static class ViewHolderreportsales extends RecyclerView.ViewHolder
    {
        TextView textview_title,textview_des,textview_date,textview_count,textview_price;
        ImageView imageView_status;

        public ViewHolderreportsales(@NonNull View itemView)
        {
            super(itemView);
            imageView_status = itemView.findViewById(R.id.imageviewshop_reportsale_status);
            textview_title = itemView.findViewById(R.id.textview_shop_reportsale_title);
            textview_des = itemView.findViewById(R.id.textview_shop_reportsale_des);
            textview_date = itemView.findViewById(R.id.textview_shop_reportsale_date);
            textview_count = itemView.findViewById(R.id.textview_shop_reportsale_count);
            textview_price = itemView.findViewById(R.id.textview_shop_reportsale_price);
        }
    }
}
