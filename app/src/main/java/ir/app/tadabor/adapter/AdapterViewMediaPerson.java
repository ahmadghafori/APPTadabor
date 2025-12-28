package ir.app.tadabor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.R;
import ir.app.tadabor.data.General.Tag;
import ir.app.tadabor.data.Media.Person;

public class AdapterViewMediaPerson extends  RecyclerView.Adapter<AdapterViewMediaPerson.ViewHoldermedaiperson>
{
    private Context context;
    private ArrayList<Person> personlist;

    public AdapterViewMediaPerson(Context context, ArrayList<Person> personlist)
    {
        this.context = context;
        this.personlist = personlist;
    }

    @NonNull
    @Override
    public ViewHoldermedaiperson onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.cardview_media_person,parent,false);
        return new ViewHoldermedaiperson(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHoldermedaiperson holder, int position) {
        Person person=personlist.get(position);

        holder.textview_name.setText(person.getName());
        holder.textview_type.setText(person.getType());
        Glide.with(context).load(person.getAvatar()).into(holder.avatar);
        if(person.isISGold())
            holder.border.setBackground(context.getResources().getDrawable(R.drawable.item_story));
        else
            holder.border.setBackground(context.getResources().getDrawable(R.drawable.item_media_person));
    }

    @Override
    public int getItemCount() {
        return personlist.size();
    }

    public static class ViewHoldermedaiperson extends RecyclerView.ViewHolder
    {
        TextView textview_name;
        TextView textview_type;
        CircleImageView avatar;
        View border;

        public ViewHoldermedaiperson(@NonNull View itemView)
        {
            super(itemView);
            textview_name = itemView.findViewById(R.id.textview_carditem_person_name);
            textview_type = itemView.findViewById(R.id.textview_carditem_person_type);
            avatar = itemView.findViewById(R.id.imageview_carditem_media_person_Image);
            border = itemView.findViewById(R.id.imageview_carditem_media_person_border);
        }
    }
}
