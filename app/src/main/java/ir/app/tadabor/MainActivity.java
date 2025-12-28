package ir.app.tadabor;

import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;

import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import java.util.ArrayList;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Person.APIPerson;
import ir.app.tadabor.data.Calender.Event;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.databinding.ActivityMainBinding;
import ir.app.tadabor.handler.ImageLoader;
import ir.app.tadabor.handler.PageManagment;
import ir.app.tadabor.ui.notif.NotifFragment;
import ir.app.tadabor.ui.program.ProgramFragment;
import ir.app.tadabor.ui.search.SearchFragment;
import ir.app.tadabor.ui.vitrin.VitrinFragment;

public class MainActivity extends AppCompatActivity
{
    private ActivityMainBinding binding;
    private BottomNavigationView bottomnavview;
    private int IDItemActive;
    private MainActivityViewModel viewModel;
    private CustomProgressDialog progressDialog;

    private void ChnageFragment(Fragment fragment)
    {
        TextView username = findViewById(R.id.textview_navigation_username);
        username.setText(Pipline.profile.getName() + " "+Pipline.profile.getFamily());

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();


        progressDialog.dismiss();
    }

    @Override
    protected void onRestart()
    {
        super.onRestart();

        progressDialog = new CustomProgressDialog(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ImageLoader.LoadAvatar(getApplicationContext(),binding.getRoot());

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        bottomnavview = findViewById(R.id.nav_view);

        LoadVitrin();

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                if(item.getItemId()!=IDItemActive)
                {
                    progressDialog.show();

                    IDItemActive=item.getItemId();
                    switch (item.getItemId())
                    {
                        case R.id.menu_navigation_vitrin:
                            LoadVitrin();
                            break;
                        case R.id.menu_navigation_program:
                            ChnageFragment(new ProgramFragment());
                            bottomnavview.setSelectedItemId(R.id.menu_navigation_program);
                            break;
                        case R.id.menu_navigation_notif:
                            ChnageFragment(new NotifFragment());
                            bottomnavview.setSelectedItemId(R.id.menu_navigation_notif);
                            break;
                        case R.id.menu_navigation_search:
                            ChnageFragment(new SearchFragment());
                            bottomnavview.setSelectedItemId(R.id.menu_navigation_search);
                            break;
                    }
                }
                return true;
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        progressDialog = new CustomProgressDialog(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        bottomnavview = findViewById(R.id.nav_view);

        if (savedInstanceState == null)
            LoadVitrin();

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                if(item.getItemId()!=IDItemActive)
                {
                    progressDialog.show();

                    IDItemActive=item.getItemId();
                    switch (item.getItemId())
                    {
                        case R.id.menu_navigation_vitrin:
                            LoadVitrin();
                            break;
                        case R.id.menu_navigation_program:
                            ChnageFragment(new ProgramFragment());
                            bottomnavview.setSelectedItemId(R.id.menu_navigation_program);
                            break;
                        case R.id.menu_navigation_notif:
                            ChnageFragment(new NotifFragment());
                            bottomnavview.setSelectedItemId(R.id.menu_navigation_notif);
                            break;
                        case R.id.menu_navigation_search:
                            ChnageFragment(new SearchFragment());
                            bottomnavview.setSelectedItemId(R.id.menu_navigation_search);
                            break;
                    }
                }
                return true;
            }
        });

        ImageLoader.LoadAvatar(getApplicationContext(),binding.getRoot());
    }

    @Override
    public void onBackPressed()
    {
        ImageLoader.LoadAvatar(getApplicationContext(),binding.getRoot());
        if(PageManagment.Pop()==R.layout.fragment_vitrin)
        {
            String ss ="";
        }
        super.onBackPressed();
    }

    private void LoadVitrin()
    {
        viewModel = new ViewModelProvider(this).get(MainActivityViewModel.class);
        viewModel.getLoadingState().observe(this, isLoading ->
        {
            if (isLoading) {
                progressDialog.show();
            } else {
                progressDialog.dismiss();
                ChnageFragment(new VitrinFragment());
                bottomnavview.setSelectedItemId(R.id.menu_navigation_vitrin);
            }
        });

        viewModel.geteventlist().observe(this, new Observer<ArrayList<Event>>() {
            @Override
            public void onChanged(ArrayList<Event> events) {
                if(events.size()>0) {
                    Pipline.event=new ArrayList<>();
                    Pipline.event.addAll(events);
                    TextView Numberday = findViewById(R.id.textview_vitrin_datebox_number);
                    Numberday.setText(events.get(0).day.toString());

                    TextView Nameday = findViewById(R.id.textview_vitrin_datebox_name);
                    Nameday.setText(events.get(0).getMonthName());

                    TextView prdate = findViewById(R.id.textview_datebox_shamsi);
                    prdate.setText(events.get(0).getDateShamsi());

                    TextView ardate = findViewById(R.id.textview_datebox_gamari);
                    ardate.setText(events.get(0).getDateGhamari());

                    TextView mldate = findViewById(R.id.textview_datebox_miladi);
                    mldate.setText(events.get(0).getDateMiladi());

                }
            }
        });

        if (viewModel.getLoadingState().getValue() == null || viewModel.getLoadingState().getValue()) {
            viewModel.GetDataSlider(0);
        }
    }

    public void hideBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.nav_view);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.GONE);
        }
    }
    public void showBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.nav_view);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.VISIBLE);
        }
    }
}