package ir.app.tadabor.program.IO;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import ir.app.tadabor.R;

public class IOTadabor extends AppCompatActivity
{
    private BottomNavigationView bottomnavview;
    boolean ststu=false;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_io);

        bottomnavview = findViewById(R.id.menu_view_tadaborio);
        if (savedInstanceState == null)
        {
            bottomnavview.setSelectedItemId(R.id.menu_io_manage);
        }

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                switch (item.getItemId())
                {
                    case R.id.menu_io_back:
                        finish();
                        break;
                }
                return true;
            }
        });


        ImageView iobut=findViewById(R.id.imageview_io_setio);
        iobut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(ststu)
                {
                    iobut.setBackground(getResources().getDrawable(R.drawable.iobutton));
                    ststu=false;
                }
                else
                {
                    iobut.setBackground(getResources().getDrawable(R.drawable.iobuttongrrn));
                    ststu=true;
                }
            }
        });
    }
}