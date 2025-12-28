package ir.app.tadabor.program.Tadabor.Quran.ui.sureh;

import static android.app.Activity.RESULT_OK;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterViewAyehList;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Tadabor.Quran.Audio;
import ir.app.tadabor.data.Tadabor.Quran.Ayeh;
import ir.app.tadabor.data.Tadabor.Quran.Sureh;
import ir.app.tadabor.handler.PlayAduioWordByWord;
import ir.app.tadabor.handler.ScreenUtils;
import ir.app.tadabor.handler.VideoPlayerActivity;
import ir.app.tadabor.program.Tadabor.Quran.Quran;
import ir.app.tadabor.program.Tadabor.Quran.QuranViewModel;

public class SurehFragment extends Fragment
{
    private int position;
    private RecyclerView recyclerview_ayehlist;
    private ImageView playaduio,Next,Back,Translate;
    private TextView SurehName;
    private PlayAduioWordByWord audioword;
    private CustomProgressDialog progressDialog;
    private ArrayList<Ayeh> AyehListTemp =new ArrayList<>();
    private AdapterViewAyehList adviewayehlist;
    private int Step = 20;
    private APIBook api =new APIBook();
    ActivityResultLauncher<Intent> launcher;
    public SurehFragment(int position)
    {
        this.position = position;
    }

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                audioword.Stop();
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        };

        if (getActivity() instanceof Quran) {
            ((Quran) getActivity()).hideBottomNavigationView();
        }

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        boolean liked = result.getData().getBooleanExtra("liked", false);
                        //viewModel.setLiked(liked);
                    }
                }
        );

        requireActivity().getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_sureh, container, false);
    }

    @Override
    public void onDestroyView()
    {
        super.onDestroyView();
        if (getActivity() instanceof Quran)
        {
            ((Quran) getActivity()).showBottomNavigationView();
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        QuranViewModel viewModel = new ViewModelProvider(requireActivity()).get(QuranViewModel.class);
        Sureh sureh = viewModel.getsureh(position);

        progressDialog = new CustomProgressDialog(getContext());
        viewModel.getLoadingAyehState().observe(getViewLifecycleOwner(),isLoadingAyeh->
        {
            if (isLoadingAyeh) {
                progressDialog.show();
            } else {
                progressDialog.dismiss();
            }
        });

        Back = view.findViewById(R.id.Imageview_sureh_backsureh);
        Next = view.findViewById(R.id.Imageview_sureh_nextsureh);
        SurehName = view.findViewById(R.id.Textview_sureh_surehname);
        Translate = view.findViewById(R.id.ImageView_sureh_TranslateTadabor);

        Next.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(position+1<viewModel.getsurehlist().getValue().size())
                {
                    position++;
                    Sureh sureh  = viewModel.getsureh(position);
                    AyehListTemp=new ArrayList<>();
                    LoadSureh(view,viewModel,sureh);
                }
            }
        });

        Back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(position>0)
                {
                    position--;
                    Sureh sureh  = viewModel.getsureh(position);
                    AyehListTemp=new ArrayList<>();
                    LoadSureh(view,viewModel,sureh);
                }
            }
        });

        if(Pipline.languageIDSureh==3) {
            Translate.setBackgroundResource(R.drawable.translatechnage);
        }
        else {
            Translate.setBackgroundResource(R.drawable.translate);
        }

        Translate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                audioword.Stop();
                if(Pipline.languageIDSureh==1) {
                    Translate.setBackgroundResource(R.drawable.translatechnage);
                    Pipline.languageIDSureh = 3;
                }
                else {
                    Translate.setBackgroundResource(R.drawable.translate);
                    Pipline.languageIDSureh = 1;
                }

                Sureh sureh  = viewModel.getsureh(position);
                AyehListTemp=new ArrayList<>();
                LoadSureh(view,viewModel,sureh);
            }
        });

        viewModel.getAyehList().observe(getViewLifecycleOwner(), new Observer<ArrayList<Ayeh>>()
        {
            @Override
            public void onChanged(ArrayList<Ayeh> ayehs)
            {
                if(ayehs!=null)
                {
                    if(ayehs.size()>0)
                    {
                        if(AyehListTemp.size()>0)
                        {
                            if(adviewayehlist!=null)
                            {
                                adviewayehlist.addItems(ayehs);
                                adviewayehlist.notifyDataSetChanged();
                            }
                        }
                        else
                        {
                            AyehListTemp.addAll(ayehs);
                            Sureh Item = viewModel.getsureh(position);
                            LoadUI(view, ayehs, viewModel,Item);
                        }
                    }
                }
            }
        });

        LoadSureh(view,viewModel,sureh);
    }

    public void LoadSureh(View view,QuranViewModel viewModel,Sureh Item)
    {
        if(Item!=null)
        {
            SurehName.setText(Item.getArabic_Name());

            int count = Item.getAyeh_Count();
            Step = count;
            //if(count>20)
              //  count = 20;

            if(position==0)
            {
                Back.setBackgroundResource(R.drawable.icon_next_disibale);
            }
            else
            {
                Back.setBackgroundResource(R.drawable.icon_next);
            }

            if(position+1>=viewModel.getsurehlist().getValue().size())
            {
                Next.setBackgroundResource(R.drawable.icon_next_disibale);
            }
            else
            {
                Next.setBackgroundResource(R.drawable.icon_next);
            }

            viewModel.GetDataAyeh(Item.getID(),1,count);

            viewModel.getAudio().observe(getViewLifecycleOwner(), new Observer<Audio>() {
                @Override
                public void onChanged(Audio audio)
                {
                    if(adviewayehlist!=null)
                    {
                        playaduio = view.findViewById(R.id.ImageView_sureh_playaduio);
                        int playicon = R.drawable.icon_stop;
                        int puseicon = R.drawable.icon_play;

                        audioword = new PlayAduioWordByWord(getContext(), audio, adviewayehlist);
                        audioword.WarmAudio();
                        playaduio.setOnClickListener(new View.OnClickListener()
                        {
                            @Override
                            public void onClick(View v)
                            {
                                try
                                {
                                    if (audioword.Status())
                                    {
                                        playaduio.setBackground(getContext().getResources().getDrawable(puseicon));
                                        audioword.Stop();
                                    } else {
                                        playaduio.setBackground(getContext().getResources().getDrawable(playicon));
                                        audioword.Play();
                                    }
                                }
                                catch (Exception ex)
                                {
                                    Toast.makeText(getContext(),"برای پخش صوت مشکلی پیش آمده",Toast.LENGTH_LONG);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public void LoadUI(View view,ArrayList<Ayeh> ayeh,QuranViewModel viewModel,Sureh Item)
    {
        Item.setISseen(true);

        LinearLayoutManager layoutManagercermanylist= new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerview_ayehlist = view.findViewById(R.id.recyclerview_ayeh_list);
        recyclerview_ayehlist.setLayoutManager(layoutManagercermanylist);
        recyclerview_ayehlist.setHasFixedSize(true);

        adviewayehlist = new AdapterViewAyehList(getContext(),ayeh,recyclerview_ayehlist);
        recyclerview_ayehlist.setAdapter(adviewayehlist);
        adviewayehlist.notifyDataSetChanged();

        recyclerview_ayehlist.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager != null)
                {
                    int lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();

                    if (lastVisibleItemPosition >= Step-5)
                    {
                        if(Step<Item.getAyeh_Count())
                        {
                            int From = Step;
                            Step+=20;
                            int To = Step;
                            if(To>=Item.getAyeh_Count())
                            {
                                To = Item.getAyeh_Count();
                            }
                            viewModel.GetDataAyeh(Item.getID(),From,To);
                        }
                    }
                }
            }
        });

        //===========================================================================>

        ImageView BookView = view.findViewById(R.id.ImageView_sureh_book);
        BookView.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                
            }
        });

        ImageView archiveicon=view.findViewById(R.id.ImageView_sureh_archive);
        if(Item.isISSave())
            archiveicon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_archivefill_read));
        else
            archiveicon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_archive));

        archiveicon.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Item.setISSave(!Item.isISSave());
                if(Item.isISSave())
                    archiveicon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_archivefill_read));
                else
                    archiveicon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_archive));

                api.ChangeAtrSureh(Long.parseLong(Pipline.UserID),Item.getID(),Item.isISSave(),4);
            }
        });

        ImageView favoriticon=view.findViewById(R.id.ImageView_sureh_favorit);
        if(Item.isISFavourite())
            favoriticon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_faworitfill_read));
        else
            favoriticon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_faworit));

        favoriticon.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Item.setISFavourite(!Item.isISFavourite());
                if(Item.isISFavourite())
                    favoriticon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_faworitfill_read));
                else
                    favoriticon.setBackground(getContext().getResources().getDrawable(R.drawable.icon_faworit));
                api.ChangeAtrSureh(Long.parseLong(Pipline.UserID),Item.getID(),Item.isISFavourite(),5);
            }
        });

        ImageView back=view.findViewById(R.id.ImageView_sureh_backe);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Activity activity = (Activity) v.getContext();
                ScreenUtils.keepScreenOn(activity);

                audioword.Stop();
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        ImageView videoplay=view.findViewById(R.id.ImageView_sureh_video);

        Sureh sureh=viewModel.getsureh(position);
        if(sureh.getVideo()>0)
        {
            videoplay.setVisibility(View.VISIBLE);
            videoplay.setOnClickListener(new View.OnClickListener()
            {
                @Override
                public void onClick(View v)
                {
                    if (sureh.getVideo() > 0)
                    {
                        Intent intent = new Intent(getContext(), VideoPlayerActivity.class);
                        intent.putExtra("Media_ID", sureh.getVideo());
                        intent.putExtra("Cermany_ID", sureh.getID());
                        intent.putExtra("position", position);
                        launcher.launch(intent);
                    }
                }
            });
        }
        else
        {
            videoplay.setVisibility(View.GONE);
        }
    }
}