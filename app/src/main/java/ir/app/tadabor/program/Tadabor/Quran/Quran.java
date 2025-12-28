package ir.app.tadabor.program.Tadabor.Quran;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.program.Tadabor.Quran.ui.sureh.SurehFragment;
import ir.app.tadabor.program.Tadabor.Quran.ui.tadabor.QuranlistFragment;

public class Quran extends AppCompatActivity implements OnItemClick
{
    private CustomProgressDialog progressDialog;
    private QuranViewModel viewModel;

    private BottomNavigationView bottomnavview;
    private int IDItemActive;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quran);

        viewModel = new ViewModelProvider(this).get(QuranViewModel.class);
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
        bottomnavview = findViewById(R.id.menu_view_tadaborquran);

        if (savedInstanceState == null)
        {
            ChnageFragment(1);
            bottomnavview.setSelectedItemId(R.id.menu_quran_tadabor);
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
                        case R.id.menu_quran_tadabor:
                            ChnageFragment(1);
                            bottomnavview.setSelectedItemId(R.id.menu_quran_tadabor);
                            break;
                        case R.id.menu_quran_archive:
                            ChnageFragment(2);
                            bottomnavview.setSelectedItemId(R.id.menu_quran_archive);
                            break;
                        case R.id.menu_quran_back:
                            finish();
                            break;
                    }
                }
                return true;
            }
        });

        if(Pipline.event!=null)
        {
            if (Pipline.event.size() > 0)
            {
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
        BottomNavigationView bottomNavigationView = findViewById(R.id.menu_view_tadaborquran);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.GONE);
        }
    }

    public void showBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.menu_view_tadaborquran);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.VISIBLE);
        }
    }

    private  void ChnageFragment(int ID,int position)
    {
        Fragment fragment=new QuranlistFragment(this) ;
        switch (ID)
        {
            case 1:
                fragment=new QuranlistFragment(this) ;
                break;
            case 2:
                //fragment=new QuranarchiveFragment() ;
                break;
            case 3:
                viewModel.clearAyehList();
                fragment=new SurehFragment(position) ;
                break;
        }

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout_quran, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();
    }

    private  void ChnageFragment(int ID)
    {
        ChnageFragment(ID,0);
    }

    @Override
    public void onItemClick(int position)
    {
        ChnageFragment(3,position);
    }

}