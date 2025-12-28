package ir.app.tadabor.adapter;

import android.content.Context;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParseException;
import android.graphics.drawable.PictureDrawable;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Media.Subject;

public class AdapterViewMediaSubject extends  RecyclerView.Adapter<AdapterViewMediaSubject.ViewHoldermedaisubject>
{
    private Context context;
    private ArrayList<Subject> subjectlist;

    public AdapterViewMediaSubject(Context context, ArrayList<Subject> subjectlist)
    {
        this.context = context;
        this.subjectlist = subjectlist;
    }

    @NonNull
    @Override
    public ViewHoldermedaisubject onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_media_subject,parent,false);
        return new ViewHoldermedaisubject(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHoldermedaisubject holder, int position) {
        Subject subject=subjectlist.get(position);

        holder.textview_name.setText(subject.getName());
        Glide.with(context).load(subject.getAvatar()).into(holder.avatar);

        if (!subject.isISGold())
            holder.border.setBackground(ContextCompat.getDrawable(context, R.drawable.icon_folder_normal));
        else
            holder.border.setBackground(ContextCompat.getDrawable(context, R.drawable.icon_folder_normal_gold));

    }

    @Override
    public int getItemCount() {
        return subjectlist.size();
    }

    public static class ViewHoldermedaisubject extends RecyclerView.ViewHolder
    {
        TextView textview_name;
        ImageView avatar,border;

        public ViewHoldermedaisubject(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_carditem_subjects_name);
            avatar = itemView.findViewById(R.id.imageview_carditem_media_subjects_Image);
            border = itemView.findViewById(R.id.imageview_carditem_media_subjects_border);
        }
    }

}
