package ir.app.tadabor.program.Cermany;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.databinding.ActivityMainBinding;
import ir.app.tadabor.handler.ImageLoader;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Cermany.ui.archive.CermanyArchiveFragment;
import ir.app.tadabor.program.Cermany.ui.cermanylist.CermanyListFragment;
import ir.app.tadabor.program.Cermany.ui.item.CermanyItem;
import ir.app.tadabor.program.Cermany.ui.search.CermanySearchFragment;

public class Cermany extends AppCompatActivity implements OnItemClick
{
    private BottomNavigationView bottomnavview;
    private CustomProgressDialog progressDialog;
    private int IDItemActive;

    CermanyViewModel viewModel;

    private  void ChnageFragment(int ID,int position)
    {
        Fragment fragment=new CermanyListFragment(this) ;
        switch (ID)
        {
            case 1:
                fragment=new CermanyListFragment(this) ;
                break;
            case 2:
                fragment=new CermanyArchiveFragment() ;
                break;
            case 3:
                fragment=new CermanySearchFragment() ;
                break;
            case 4:
                fragment=new CermanyItem(position) ;
                break;
        };
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout_cermany, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();
    }
    private  void ChnageFragment(int ID)
    {
        ChnageFragment(ID,0);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cermany);

        hideSystemUI();

        viewModel = new ViewModelProvider(this).get(CermanyViewModel.class);
        progressDialog = new CustomProgressDialog(this);

        viewModel.getLoadingState().observe(this, isLoading -> {
            if (isLoading) {
                progressDialog.show();
            } else {
                progressDialog.dismiss();
                LoadUI(savedInstanceState);
            }
        });

        viewModel.GetData();
    }
    public void LoadUI(Bundle savedInstanceState)
    {
        bottomnavview = findViewById(R.id.menu_view_cermany);

        ViewCompat.setOnApplyWindowInsetsListener(bottomnavview, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    v.getPaddingLeft(),
                    v.getPaddingTop(),
                    v.getPaddingRight(),
                    systemBars.bottom // فقط این مهمه
            );
            return insets;
        });

        if (savedInstanceState == null)
        {
            ChnageFragment(1);
            bottomnavview.setSelectedItemId(R.id.menu_cermany_home);
        }

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                if(item.getItemId()!=IDItemActive)
                {
                    IDItemActive=item.getItemId();
                    switch (item.getItemId())
                    {
                        case R.id.menu_cermany_home:
                            ChnageFragment(1);
                            bottomnavview.setSelectedItemId(R.id.menu_cermany_home);
                            break;
                        case R.id.menu_cermany_archive:
                            ChnageFragment(2);
                            bottomnavview.setSelectedItemId(R.id.menu_cermany_archive);
                            break;
                        case R.id.menu_cermany_search:
                            ChnageFragment(3);
                            bottomnavview.setSelectedItemId(R.id.menu_cermany_search);
                            break;
                        case R.id.menu_cermany_back:
                            finish();
                            break;
                    }
                }
                return true;
            }
        });

        if(Pipline.event!=null) {
            if (Pipline.event.size() > 0) {
                TextView username = findViewById(R.id.textview_navigation_username);
                username.setText(Pipline.profile.getName() + " "+Pipline.profile.getFamily());

                TextView Numberday = findViewById(R.id.textview_vitrin_datebox_number);
                Numberday.setText(Pipline.event.get(0).day.toString());

                TextView Nameday = findViewById(R.id.textview_vitrin_datebox_name);
                Nameday.setText(Pipline.event.get(0).getMonthName());

                TextView prdate = findViewById(R.id.textview_datebox_shamsi);
                prdate.setText(Pipline.event.get(0).getDateShamsi());

                TextView ardate = findViewById(R.id.textview_datebox_gamari);
                ardate.setText(Pipline.event.get(0).getDateGhamari());

                TextView mldate = findViewById(R.id.textview_datebox_miladi);
                mldate.setText(Pipline.event.get(0).getDateMiladi());
            }
        }
    }
    public void hideBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.menu_view_cermany);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.GONE);
        }
    }
    public void showBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.menu_view_cermany);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.VISIBLE);
        }
    }
    @Override
    public void onItemClick(int position) {
        ChnageFragment(4,position);
    }

    @Override
    protected void onResume()
    {
        super.onResume();
        hideSystemUI();
    }
    private void hideSystemUI()
    {
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        ImageLoader.LoadAvatar(getApplicationContext(),binding.getRoot());

        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }
}