package ir.app.tadabor.program.Garargah;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import java.text.NumberFormat;
import java.util.Locale;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Charity.APICharity;
import ir.app.tadabor.API.Service.Paymnet.APIPaymnet;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterImageSlider;
import ir.app.tadabor.adapter.AdapterViewHandselItem;
import ir.app.tadabor.data.Handsel.Handsel;
import ir.app.tadabor.interfaceitem.OnItemClick;
import saman.zamani.persiandate.PersianDate;

public class Garargah extends AppCompatActivity
{
    private BottomNavigationView bottomnavview;
    private ViewPager2 viewPager;
    private LinearLayout popoppayment,randombutton,newRandom;
    private ImageView popoopclose;
    private Button popoopcansel;
    GarargahViewModel viewModel;

    private TextView BoxPayment_Title,BoxPayment_Cap;
    private EditText BoxPayment_price;
    private Button  BoxPayment_Pay100,BoxPayment_Pay50,BoxPayment_Pay150,BoxPayment_Pay200;
    private CustomProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_garargah);

        viewModel = new ViewModelProvider(this).get(GarargahViewModel.class);
        progressDialog = new CustomProgressDialog(this);

        viewModel.getLoadingState().observe(this, isLoading ->
        {
            if (isLoading)
            {
                progressDialog.show();
            }
            else
            {
                progressDialog.dismiss();
                LoadUI(savedInstanceState);
            }
        });

        viewModel.GetData();
    }

    public void LoadUI(Bundle savedInstanceState)
    {
        bottomnavview = findViewById(R.id.menu_view_tadaborhandsel);

        randombutton = findViewById(R.id.linerlayout_handsel_random);
        newRandom = findViewById(R.id.linerlayout_handsel_randomnew);

        popoppayment = findViewById(R.id.linerlayout_handsel_popoop);
        popoppayment.setVisibility(View.GONE);

        //=====================BOXPAYMENT==========================
        BoxPayment_Title = findViewById(R.id.textview_title_handsel_box);
        BoxPayment_Cap= findViewById(R.id.textview_title_handsel);
        BoxPayment_price = findViewById(R.id.edittext_input_handsel_price);
        BoxPayment_Pay50 = findViewById(R.id.button_handsel_price500000);
        BoxPayment_Pay100 = findViewById(R.id.button_handsel_price1000000);
        BoxPayment_Pay150 = findViewById(R.id.button_handsel_price1500000);
        BoxPayment_Pay200 = findViewById(R.id.button_handsel_price2000000);

        BoxPayment_price.addTextChangedListener(new TextWatcher() {
            private String current = "";

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().equals(current)) {
                    BoxPayment_price.removeTextChangedListener(this);

                    String cleanString = s.toString().replaceAll(",", "");

                    try {
                        long parsed = Long.parseLong(cleanString);

                        String formatted = NumberFormat.getInstance(Locale.US).format(parsed);

                        current = formatted;
                        BoxPayment_price.setText(formatted);
                        BoxPayment_price.setSelection(formatted.length());
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }

                    BoxPayment_price.addTextChangedListener(this);
                }
            }
        });

        BoxPayment_Pay50.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChnageButtonSelectPrice(50);
            }
        });

        BoxPayment_Pay100.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChnageButtonSelectPrice(100);
            }
        });

        BoxPayment_Pay150.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChnageButtonSelectPrice(150);
            }
        });

        BoxPayment_Pay200.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChnageButtonSelectPrice(200);
            }
        });

        //=========================================================

        popoopclose = findViewById(R.id.imageview_handsel_popoop_close);
        popoopcansel = findViewById(R.id.linerlayout_handsel_popoop_cansel);

        popoopclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBottomNavigationView();
                popoppayment.setVisibility(View.GONE);
            }
        });

        popoopcansel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showBottomNavigationView();
                popoppayment.setVisibility(View.GONE);
            }
        });

        randombutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(popoppayment.getVisibility()==View.GONE)
                {
                    RandomPrice();
                }
                else
                {
                    showBottomNavigationView();
                    popoppayment.setVisibility(View.GONE);
                }
            }
        });

        newRandom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                RandomPrice();
            }
        });

        if (savedInstanceState == null)
        {
            bottomnavview.setSelectedItemId(R.id.menu_handsel_tadabor);
        }

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                switch (item.getItemId())
                {
                    case R.id.menu_handsel_back:
                        finish();
                        break;
                }
                return true;
            }
        });

        viewPager = findViewById(R.id.framelayout_handsel_slider);

        if(viewModel.gethandselslider().getValue() != null)
        {
            AdapterImageSlider adsslider = new AdapterImageSlider(this, viewModel.gethandselslider().getValue());
            viewPager.setAdapter(adsslider);
            adsslider.notifyDataSetChanged();

            Handler handler = new Handler(Looper.getMainLooper());
            Runnable runnable = new Runnable() {
                @Override
                public void run() {
                    int currentItem = viewPager.getCurrentItem();

                    if((currentItem+1)<viewModel.gethandsellist().getValue().size())
                        currentItem++;
                    else
                        currentItem=0;

                    viewPager.setCurrentItem(currentItem);
                    handler.postDelayed(this, 9000);
                }
            };
            handler.postDelayed(runnable, 9000);
        }

        RecyclerView recyclerviewhandssel = findViewById(R.id.recyclerview_handsel_item);
        recyclerviewhandssel.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener()
        {
            @Override
            public void onGlobalLayout()
            {
                recyclerviewhandssel.getViewTreeObserver().removeOnGlobalLayoutListener(this);

                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(Garargah.this);
                flexboxLayoutManager.setFlexDirection(FlexDirection.ROW);
                flexboxLayoutManager.setJustifyContent(JustifyContent.SPACE_BETWEEN);

                recyclerviewhandssel.setLayoutManager(flexboxLayoutManager);
                //recyclerviewhandssel.setHasFixedSize(true);

                AdapterViewHandselItem adviewhothandsel = new AdapterViewHandselItem(Garargah.this, viewModel.gethandsellist().getValue(), new OnItemClick() {
                    @Override
                    public void onItemClick(int position) {
                        Handsel handsel = viewModel.gethandsellist().getValue().get(position);

                        popoppayment.setVisibility(View.VISIBLE);
                        BoxPayment_Title.setText("فرصت همدلی");
                        BoxPayment_Cap.setText("کمک های مردمی به "+handsel.getName());
                        hideBottomNavigationView();

                        //ChnageButtonSelectPrice(0);

                        LinearLayout Normal = findViewById(R.id.LinearLayout_Handsel_Normal);
                        LinearLayout Register = findViewById(R.id.LinearLayout_Handsel_Register);
                        EditText text_selected_date = findViewById(R.id.edittext_input_handsel_date_register);
                        Button Pey = findViewById(R.id.button_payment_handsel);

                        Pey.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v)
                            {
                                APIPaymnet payment = new APIPaymnet();
                                var url =  payment.PaymentUrl(12000000,"242346234762");

                                if(url.length()>0) {
                                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                                    intent.addCategory(Intent.CATEGORY_BROWSABLE);
                                    v.getContext().startActivity(intent);
                                }
                            }
                        });

                        if(handsel.getType()==2)
                        {
                            Normal.setVisibility(View.GONE);
                            Register.setVisibility(View.VISIBLE);

                            Normal.setVisibility(View.GONE);
                            Register.setVisibility(View.VISIBLE);

                            PersianDate today = new PersianDate();
                            String todayStr = today.getShYear() + "/" + today.getShMonth() + "/" + today.getShDay();

                            PersianDate oneYearLater = new PersianDate();
                            oneYearLater.addYear();

                            String oneYearLaterStr = oneYearLater.getShYear() + "/" + oneYearLater.getShMonth() + "/" + oneYearLater.getShDay();
                            text_selected_date.setText( "از " + todayStr + " تا " + oneYearLaterStr);

                        }
                        else
                        {
                            Normal.setVisibility(View.VISIBLE);
                            Register.setVisibility(View.GONE);
                        }
                    }
                });
                recyclerviewhandssel.setAdapter(adviewhothandsel);
                adviewhothandsel.notifyDataSetChanged();
            }
        });
    }
    public void RandomPrice()
    {
        APICharity cherty =new APICharity();
        Handsel handsel = cherty.GetCharityRandom();

        if(handsel!=null)
        {
            hideBottomNavigationView();
            popoppayment.setVisibility(View.VISIBLE);
            BoxPayment_Title.setText("فرصت همدلی تصادفی");
            BoxPayment_Cap.setText("کمک های مردمی به " + handsel.getName());
            BoxPayment_price.setText(Integer.toString((int)handsel.getPrice()));
        }
    }
    public void ChnageButtonSelectPrice(int price)
    {
        BoxPayment_Pay50.setBackgroundResource(R.drawable.item_handsel_prices);
        BoxPayment_Pay100.setBackgroundResource(R.drawable.item_handsel_prices);
        BoxPayment_Pay150.setBackgroundResource(R.drawable.item_handsel_prices);
        BoxPayment_Pay200.setBackgroundResource(R.drawable.item_handsel_prices);
        BoxPayment_price.setText("0");

        switch (price)
        {
            case 50:
                BoxPayment_Pay50.setBackgroundResource(R.drawable.item_handsel_priceselect);
                BoxPayment_price.setText("500000");
                break;
            case  100:
                BoxPayment_Pay100.setBackgroundResource(R.drawable.item_handsel_priceselect);
                BoxPayment_price.setText("1000000");
                break;
            case 150:
                BoxPayment_Pay150.setBackgroundResource(R.drawable.item_handsel_priceselect);
                BoxPayment_price.setText("1500000");
                break;
            case 200:
                BoxPayment_Pay200.setBackgroundResource(R.drawable.item_handsel_priceselect);
                BoxPayment_price.setText("2000000");
                break;
        }
    }
    public void hideBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.menu_view_tadaborhandsel);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.GONE);
        }
    }
    public void showBottomNavigationView() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.menu_view_tadaborhandsel);
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(View.VISIBLE);
        }
    }

}