package ir.app.tadabor.adapter;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.handler.ImageLoader;
import ir.app.tadabor.handler.ShareHelper;
import ir.app.tadabor.interfaceitem.OnItemClick;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class AdapterViewCermanyList extends  RecyclerView.Adapter<AdapterViewCermanyList.ViewHolderCermanyList>
{
    public Context context;
    private ArrayList<CermanyItem> cermanylist;
    private OnItemClick listener;
    private ImageLoader imageLoader=new ImageLoader();

    APICermany api =new APICermany();

    public AdapterViewCermanyList(Context context, ArrayList<CermanyItem> cermanylist, OnItemClick listener)
    {
        this.context = context;
        this.cermanylist = cermanylist;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderCermanyList onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_cermany_item,parent,false);
        return new ViewHolderCermanyList(view);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCermanyList holder, @SuppressLint("RecyclerView") int position) {
        CermanyItem cermany = cermanylist.get(position);

        float corners =  context.getResources().getDimension(R.dimen.border_corners_news);

        holder.HistoryVideo.setVisibility(View.GONE);

        holder.CermanyCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        holder.FrameLayoutLive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(position);
            }
        });

        holder.ItemOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(position);
            }
        });

        holder.Title.setText(cermany.getTitle());
        holder.Description.setText(cermany.getDescription());
        holder.StartDate.setText(cermany.getStartdate());
        holder.StartTime.setText(cermany.getStartTime());

        holder.HistoryName.setText(cermany.getTitle());
        holder.HistoryTime.setText(cermany.getStartTime());
        holder.HistoryDate.setText(cermany.getStartdate());

        if(cermany.isArchive())
        {
            holder.Archive.setBackgroundResource(R.drawable.icon_archivefill);
            holder.HistoryArchive.setBackgroundResource(R.drawable.icon_archivefill);
        }

        if(cermany.isFavorite())
        {
            holder.Favorite.setBackgroundResource(R.drawable.icon_faworitfill);
            holder.HistoryFavorite.setBackgroundResource(R.drawable.icon_faworitfill);
        }

        holder.Archive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ISArchive(holder,position);
            }
        });

        holder.Favorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ISFavorite(holder,position);
            }
        });

        imageLoader.loadImageAsync(cermany.getImageID(), context, holder.ImageCermany,true,1);

        imageLoader.loadImageAsync(cermany.getImageID(), context, holder.HistoryAvatar,true,0);

        holder.HistoryShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ISShare(v.getContext(),cermany.getID(),cermany.getTitle(),cermany.getDescription());
            }
        });

        if(cermany.isLive() || cermany.isCommingsoon())
        {
            holder.FrameLayoutLive.setVisibility(View.VISIBLE);
            holder.FrameLayoutHistory.setVisibility(View.GONE);

            if(cermany.isRegister())
            {
                holder.RegisterLiner.setVisibility(View.VISIBLE);
                holder.RegisterButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        String url = cermany.getRegisterLink();
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(url));
                        context.startActivity(intent);
                    }
                });
            }
            else
            {
                holder.RegisterLiner.setVisibility(View.GONE);
            }

            if(cermany.isLive())
            {
                holder.CommingSoonStatus.setVisibility(View.GONE);
                holder.LiveStatus.setVisibility(View.VISIBLE);
            }
            else
            {
                holder.CommingSoonStatus.setVisibility(View.VISIBLE);
                holder.LiveStatus.setVisibility(View.GONE);
            }

            holder.handler.postDelayed(new Runnable()
            {
                @Override
                public void run() {
                    if (holder.CurrentPosition < cermany.getPersonList().size()) {
                        holder.RecyclerViewPersonList.smoothScrollToPosition(holder.CurrentPosition);
                        holder.CurrentPosition++;
                    } else {
                        holder.CurrentPosition = 0; // اگر به انتها رسیدید، دوباره از اول شروع کنید
                    }
                    holder.handler.postDelayed(this, 10000); // هر 30 ثانیه
                }
            }, 10000);

            holder.HistoryFavorite.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ISFavorite(holder,position);
                }
            });

            holder.HistoryArchive.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ISArchive(holder,position);
                }
            });

            holder.RecyclerViewPersonList.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
            //holder.RecyclerViewPersonList.setHasFixedSize(true);

            AdapterViewCermanyListPerson adviewpersonlist = new AdapterViewCermanyListPerson(context,cermany.getPersonList());
            holder.RecyclerViewPersonList.setAdapter(adviewpersonlist);
            adviewpersonlist.notifyDataSetChanged();

        }
        else
        {
            holder.FrameLayoutLive.setVisibility(View.GONE);
            holder.FrameLayoutHistory.setVisibility(View.VISIBLE);
            holder.CommingSoonStatus.setVisibility(View.GONE);
            holder.LiveStatus.setVisibility(View.GONE);
        }
    }

    private void ISShare(Context context,int IDCermany, String title, String message)
    {
        String Title_Pure = android.text.Html.fromHtml(title).toString();
        String Message_Pure = android.text.Html.fromHtml(message).toString();

        if(Title_Pure.length()>10)
            Title_Pure = Title_Pure.substring(0,10);

        if(Message_Pure.length()>100)
            Message_Pure = Message_Pure.substring(0,100);

        ShareHelper shareHelper = new ShareHelper(context);
        shareHelper.share(Title_Pure, Message_Pure, shareHelper.ShareLinkCermany(IDCermany));
    }

    private boolean ISArchive(ViewHolderCermanyList holder,int index)
    {
        CermanyItem cermany = cermanylist.get(index);
        if(cermanylist.get(index).isArchive())
        {
            api.CermanySave(cermany.getID(),false);
            cermanylist.get(index).setArchive(false);
            holder.Archive.setBackgroundResource(R.drawable.icon_archive);
            holder.HistoryArchive.setBackgroundResource(R.drawable.icon_archive);
        }
        else
        {
            api.CermanySave(cermany.getID(),true);
            cermanylist.get(index).setArchive(true);
            holder.Archive.setBackgroundResource(R.drawable.icon_archivefill);
            holder.HistoryArchive.setBackgroundResource(R.drawable.icon_archivefill);
        }

        return cermanylist.get(index).isArchive();
    }

    private boolean ISFavorite(ViewHolderCermanyList holder,int index)
    {
        CermanyItem cermany = cermanylist.get(index);
        if(cermanylist.get(index).isFavorite())
        {
            api.CermanyLike(cermany.getID(),false);
            cermanylist.get(index).setFavorite(false);
            holder.Favorite.setBackgroundResource(R.drawable.icon_faworit);
            holder.HistoryFavorite.setBackgroundResource(R.drawable.icon_faworit);
        }
        else
        {
            api.CermanyLike(cermany.getID(),true);
            cermanylist.get(index).setFavorite(true);
            holder.Favorite.setBackgroundResource(R.drawable.icon_faworitfill);
            holder.HistoryFavorite.setBackgroundResource(R.drawable.icon_faworitfill);
        }

        return cermanylist.get(index).isArchive();
    }

    @Override
    public int getItemCount() {
        return cermanylist.size();
    }

    public static class  ViewHolderCermanyList extends RecyclerView.ViewHolder
    {
        int CurrentPosition;
        Handler handler;
        CardView CermanyCard;
        TextView Title,Description,StartDate,StartTime,HistoryName,HistoryTime,HistoryDate;
        ImageView Archive,Favorite,ImageCermany,HistoryArchive,HistoryShare,HistoryVideo,HistoryFavorite;
        RecyclerView RecyclerViewPersonList;
        FrameLayout FrameLayoutLive,FrameLayoutHistory;
        LinearLayout LiveStatus,CommingSoonStatus,ItemOpen,RegisterLiner;
        CircleImageView HistoryAvatar;
        Button RegisterButton;

        public ViewHolderCermanyList(@NonNull View itemView)
        {
            super(itemView);

            CermanyCard = itemView.findViewById(R.id.CardView_cardview_cermany);
            Title = itemView.findViewById(R.id.textview_cardview_cermany_title);
            Description = itemView.findViewById(R.id.textview_cardview_cermany_des);
            StartDate = itemView.findViewById(R.id.textview_cardview_cermany_startdate);
            StartTime = itemView.findViewById(R.id.textview_cardview_cermany_starttime);
            Archive = itemView.findViewById(R.id.imageview_cardview_cermany_archive);
            Favorite = itemView.findViewById(R.id.imageview_cardview_cermany_favorite);
            ImageCermany = itemView.findViewById(R.id.imageview_carditem_cermany_image);
            RecyclerViewPersonList = itemView.findViewById(R.id.recyclerview_cermany_person);
            LiveStatus = itemView.findViewById(R.id.linerlayout_carditem_cermany_box_live);
            CommingSoonStatus = itemView.findViewById(R.id.linerlayout_carditem_cermany_box_comminsson);
            FrameLayoutLive = itemView.findViewById(R.id.framelayout_carditem_cermany_livecomminsoon);
            FrameLayoutHistory = itemView.findViewById(R.id.framelayout_carditem_cermany_history);
            ItemOpen = itemView.findViewById(R.id.framelayout_carditem_cermany_historyitem);

            HistoryName = itemView.findViewById(R.id.textview_carditem_cermany_history_name);
            HistoryTime = itemView.findViewById(R.id.textview_carditem_cermany_history_time);
            HistoryDate = itemView.findViewById(R.id.textview_carditem_cermany_history_date);

            HistoryArchive = itemView.findViewById(R.id.imageview_carditem_cermany_history_archive);
            HistoryShare = itemView.findViewById(R.id.imageview_carditem_cermany_history_share);
            HistoryVideo = itemView.findViewById(R.id.imageview_carditem_cermany_history_video);
            HistoryFavorite = itemView.findViewById(R.id.imageview_carditem_cermany_history_faworit);

            HistoryAvatar = itemView.findViewById(R.id.circleimageView_carditem_cermany_history_avatar);

            RegisterLiner = itemView.findViewById(R.id.LinearLayout_RegisterCermany);
            RegisterButton = itemView.findViewById(R.id.buttonLoginRegister);

            CurrentPosition=0;
            handler=new Handler();
        }
    }
}
