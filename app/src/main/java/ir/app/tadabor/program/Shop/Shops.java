package ir.app.tadabor.program.Shop;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import ir.app.tadabor.R;
import ir.app.tadabor.program.Media.ui.person.MediaPersonFragment;
import ir.app.tadabor.program.Shop.ui.payment.ShopPaymentreportFragment;
import ir.app.tadabor.program.Shop.ui.productgroup.ShopProductgroupFragment;
import ir.app.tadabor.program.Shop.ui.savebasket.ShopSavebasketFragment;
import ir.app.tadabor.program.Shop.ui.shoplist.ShopShopFragment;

public class Shops extends AppCompatActivity
{
    private BottomNavigationView bottomnavview;
    ShopViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shops);

        viewModel = new ViewModelProvider(this).get(ShopViewModel.class);

        bottomnavview = findViewById(R.id.menu_view_shop);
        if (savedInstanceState == null)
        {
            ChnageFragment(1);
            bottomnavview.setSelectedItemId(R.id.menu_shop_shop);
        }

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                switch (item.getItemId())
                {
                    case R.id.menu_shop_back:
                        finish();
                        break;
                    case R.id.menu_shop_shop:
                        ChnageFragment(1);
                        break;
                    case R.id.menu_shop_productgroup:
                        ChnageFragment(2);
                        break;
                    case R.id.menu_shop_reportpyment:
                        ChnageFragment(3);
                        break;
                    case R.id.menu_shop_savebasket:
                        ChnageFragment(4);
                        break;
                }
                return true;
            }
        });

    }

    private  void ChnageFragment(int ID,int position)
    {
        Fragment fragment=new MediaPersonFragment() ;
        switch (ID)
        {
            case 1:
                fragment=new ShopShopFragment() ;
                break;
            case 2:
                fragment=new ShopProductgroupFragment();
                break;
            case 3:
                fragment=new ShopPaymentreportFragment();
                break;
            case 4:
                fragment=new ShopSavebasketFragment();
                break;
        }

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout_shop, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();
    }

    private  void ChnageFragment(int ID)
    {
        ChnageFragment(ID,0);
    }
}