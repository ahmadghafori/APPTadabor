package ir.app.tadabor.program.Media.ui.subjects;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;

import java.util.ArrayList;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterViewMediaPerson;
import ir.app.tadabor.adapter.AdapterViewMediaSubject;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Media.Subject;
import ir.app.tadabor.program.Media.MediaViewModel;

public class MediaSubjectsFragment extends Fragment
{
    private RecyclerView recyclerview_media_subjects;
    private CustomProgressDialog progressDialog;

    public MediaSubjectsFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().finish();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), callback);

        return inflater.inflate(R.layout.fragment_media_subjects, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        super.onViewCreated(view, savedInstanceState);

        MediaViewModel viewModel = new ViewModelProvider(requireActivity()).get(MediaViewModel.class);

        progressDialog = new CustomProgressDialog(getContext());
        viewModel.getisLoading().observe(getViewLifecycleOwner(),isLoading->
        {
            if (isLoading) {
                progressDialog.show();
            } else {
                progressDialog.dismiss();
            }
        });

        viewModel.GetData_FolderList();

        recyclerview_media_subjects = view.findViewById(R.id.recyclerview_media_subjectlist);

        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext());
        flexboxLayoutManager.setFlexDirection(FlexDirection.ROW);
        flexboxLayoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);
        recyclerview_media_subjects.setLayoutManager(flexboxLayoutManager);

        viewModel.getsubjectlist().observe(getViewLifecycleOwner(), new Observer<ArrayList<Subject>>() {
            @Override
            public void onChanged(ArrayList<Subject> subjectslist) {
                LoadList(view,subjectslist);
            }
        });
    }

    private  void LoadList(View view, ArrayList<Subject> subjectslist)
    {
        if(subjectslist!=null)
        {
            AdapterViewMediaSubject adviewcermanylist = new AdapterViewMediaSubject(getContext(),subjectslist);
            recyclerview_media_subjects.setAdapter(adviewcermanylist);
            adviewcermanylist.notifyDataSetChanged();
        }
    }
}