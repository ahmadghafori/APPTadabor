package ir.app.tadabor.program.Campaign;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.R;
import ir.app.tadabor.program.Campaign.ui.CampaignDefultFragment;
import ir.app.tadabor.program.Campaign.ui.CampaignQuranFragment;
import ir.app.tadabor.program.Campaign.ui.CampaignSurehFragment;
import ir.app.tadabor.program.Cermany.ui.archive.CermanyArchiveFragment;
import ir.app.tadabor.program.Cermany.ui.cermanylist.CermanyListFragment;
import ir.app.tadabor.program.Cermany.ui.item.CermanyItem;
import ir.app.tadabor.program.Cermany.ui.search.CermanySearchFragment;

public class Campaign extends AppCompatActivity
{
    private int IDCampaign = 1;
    private CampaignViewModel viewModel;
    private CustomProgressDialog progressDialog;
    private BottomNavigationView bottomnavview;
    private int IDItemActive;


    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campain);

        IDCampaign = getIntent().getIntExtra("IDCampaign", 1);

        viewModel = new ViewModelProvider(this).get(CampaignViewModel.class);
        progressDialog = new CustomProgressDialog(this);
        bottomnavview = findViewById(R.id.menu_view_campain);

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
                        case R.id.menu_campain_back:
                            finish();
                            break;
                    }
                }
                return true;
            }
        });


        if (savedInstanceState == null) {
            LoadUI(savedInstanceState);
        }
    }

    public void LoadUI(Bundle savedInstanceState)
    {
        Fragment fragment=new CampaignDefultFragment() ;
        switch (IDCampaign)
        {
            case 0:
                fragment=new CampaignDefultFragment() ;
                break;
            case 1:
                fragment=new CampaignQuranFragment() ;
                break;
            case 2:
                fragment=new CampaignSurehFragment() ;
                break;
        };
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout_Campain, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();
    }
}