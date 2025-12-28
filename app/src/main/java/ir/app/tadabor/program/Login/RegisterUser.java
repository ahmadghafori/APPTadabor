package ir.app.tadabor.program.Login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.User.APILogin;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Usermanagement.LoginUserPhone;

public class RegisterUser extends AppCompatActivity
{
    private EditText PhoneBox,NameBox,FamilyBox;
    private Button buttonregistr;

    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        PhoneBox = findViewById(R.id.editTextphoneRegister);
        NameBox = findViewById(R.id.editTextnameRegister);
        FamilyBox = findViewById(R.id.editTextfamilyRegister);
        buttonregistr = findViewById(R.id.buttonLoginRegister);

        String PhoneNumber = getIntent().getStringExtra("PhoneNumber");
        if(PhoneNumber!=null)
        {
            if(PhoneNumber.length()==11)
            {
                PhoneBox.setText(PhoneNumber);
                NameBox.requestFocus();
            }
        }

        buttonregistr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Name = NameBox.getText().toString();
                String Family = FamilyBox.getText().toString();
                String Phone = PhoneBox.getText().toString();

                ExecutorService executor = Executors.newSingleThreadExecutor();
                Handler handler = new Handler(Looper.getMainLooper());
                APILogin login = new APILogin();

                if(Name.length()>2)
                {
                    if(Family.length()>3)
                    {
                        if(Phone.length()==11)
                        {
                            handler.post(() -> {isLoading.postValue(true);});
                            executor.execute(() ->
                            {
                                try
                                {
                                    LoginUserPhone user  = login.RegisterUser(Name,Family,Phone);
                                    if(user.getErrorCode() == 200)
                                    {
                                        handler.post(() ->
                                        {
                                            Intent intent = new Intent(getApplicationContext(), LoginUser.class);
                                            intent.putExtra("PhoneNumber",Phone);
                                            startActivity(intent);
                                            finish();
                                        });
                                    }
                                    else
                                    {
                                        Toast.makeText(getApplicationContext(), "خطایی در ثبت نام رخ داده است دوباره برنامه را اجراء کنید",Toast.LENGTH_LONG).show();
                                    }

                                    handler.post(() -> { isLoading.postValue(false); });
                                }
                                catch (Exception e)
                                {
                                    e.printStackTrace();
                                    handler.post(() -> {isLoading.postValue(false);});
                                }
                            });

                            handler.post(() -> { isLoading.postValue(false); });
                        }
                        else
                        {
                            Toast.makeText(getApplicationContext(), "شماره خود را وارد کنید",Toast.LENGTH_LONG).show();
                        }
                    }
                    else
                    {
                        Toast.makeText(getApplicationContext(), "فامیلی خود را وارد کنید",Toast.LENGTH_LONG).show();
                    }
                }
                else
                {
                    Toast.makeText(getApplicationContext(), "نام خود را وارد کنید",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
