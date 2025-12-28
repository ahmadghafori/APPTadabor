package ir.app.tadabor.program.Login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Person.APIPerson;
import ir.app.tadabor.API.Service.User.APILogin;
import ir.app.tadabor.MainActivity;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Usermanagement.LoginUserPhone;
import ir.app.tadabor.database.DatabaseHelper;

public class LoginUser extends AppCompatActivity
{
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }

    private CountDownTimer countDownTimer;
    private Handler handler;
    private APILogin loginAPI;
    private ExecutorService executor;
    private DatabaseHelper db;
    private EditText PhoneInput,Code1,Code2,Code3,Code4;;
    private TextView timercode,sendagencode;
    private Button Login,AcceptCode;
    private InputMethodManager inputMethodManager;
    int StatusLogin =0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        hideSystemUI();

        PhoneInput = findViewById(R.id.editTextphone);
        Login = findViewById(R.id.buttonLogin);

        inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);

        PhoneInput.requestFocus();
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(PhoneInput, InputMethodManager.SHOW_IMPLICIT);
        }

        db=new DatabaseHelper(getApplicationContext());
        SQLiteDatabase slb = db.getWritableDatabase();
        db.onCreate(slb);

        String phonefromregister = getIntent().getStringExtra("PhoneNumber");

        StatusLogin = 0;

        if(phonefromregister!=null)
        {
            PhoneInput.setText(phonefromregister);
            startTimer(phonefromregister);
            StatusLogin=1;
        }

        Login.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String PhoneNumber = PhoneInput.getText().toString();
                SendSMS(PhoneNumber,getApplicationContext());
            }
        });

    }


    @Override
    protected void onResume()
    {
        super.onResume();
        hideSystemUI();
    }

    private void hideSystemUI()
    {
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

    private void SendSMS(String PhoneNumber,Context context)
    {
        if(PhoneNumber.length()==11 && PhoneNumber.substring(0,2).toString().equals("09"))
        {
            executor = Executors.newSingleThreadExecutor();
            handler = new Handler(Looper.getMainLooper());
            loginAPI = new APILogin();

            Login.setEnabled(false);
            Login.setBackgroundResource(R.drawable.item_button_downloadappdisibale);

            if (StatusLogin == 0)
            {
                handler.post(() -> {
                    isLoading.postValue(true);
                });
                executor.execute(() ->
                {
                    try {
                        LoginUserPhone user = loginAPI.LoginUser(PhoneNumber);
                        if (user.getErrorCode() == 200) {
                            handler.post(() ->
                            {
                                StatusLogin = 1;
                                startTimer(PhoneNumber);
                            });
                        } else {
                            Intent intent = new Intent(getApplicationContext(), RegisterUser.class);
                            intent.putExtra("PhoneNumber", PhoneNumber);
                            startActivity(intent);
                            finish();
                        }

                        handler.post(() -> {
                            isLoading.postValue(false);
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                        Login.setEnabled(true);
                        Login.setBackgroundResource(R.drawable.item_button_downloadapp);
                        handler.post(() -> {
                            isLoading.postValue(false);
                        });
                    }
                });
            } else if (StatusLogin == 1) {
                startTimer(PhoneNumber);
            }
        }
        else
        {
            Toast.makeText(getApplicationContext(), "َفرمت شماره همراه وارد شده درست نمی باشد",Toast.LENGTH_LONG).show();
        }
    }

    private void startTimer(String PhoneNumber)
    {
        setContentView(R.layout.activity_logincode);

        sendagencode = findViewById(R.id.TextView_SendAgenCode);
        timercode = findViewById(R.id.TextView_TimerCode);

        sendagencode.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                isLoading.postValue(true);
                StatusLogin=0;
                SendSMS(PhoneNumber,v.getContext());
            }
        });

        timercode.setVisibility(View.VISIBLE);
        sendagencode.setVisibility(View.GONE);

        Code1 = findViewById(R.id.editTextCode1);
        Code2 = findViewById(R.id.editTextCode2);
        Code3 = findViewById(R.id.editTextCode3);
        Code4 = findViewById(R.id.editTextCode4);

        addTextWatcher(Code1, Code2, Code1);
        addTextWatcher(Code2, Code3, Code1);
        addTextWatcher(Code3, Code4, Code2);
        addTextWatcher(Code4, Code1, Code3);

        Code1.requestFocus();
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(Code1, InputMethodManager.SHOW_IMPLICIT);
        }

        AcceptCode = findViewById(R.id.buttonLoginCode);
        AcceptCode.setEnabled(false);
        AcceptCode.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                String Code = GetCode();
                executor.execute(() ->
                {
                    try
                    {
                        isLoading.postValue(true);
                        LoginUserPhone user = loginAPI.LoginUserCode(PhoneNumber, Code);
                        if(user.getErrorCode() == 200)
                        {
                            Pipline.UserID = Integer.toString(user.getId());
                            Pipline.PersonID = Integer.toString(user.getIdPerson());

                            db.deleteAllUsers();
                            db.insertUser(user.getId(),user.getUsername(),user.getPassword(),user.getIdPerson());

                            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                            intent.putExtra("UserID",  Pipline.UserID);
                            intent.putExtra("PersonID",  Pipline.PersonID);
                            startActivity(intent);
                        }
                        else
                        {
                            Toast.makeText(getApplicationContext(), "سرویس با خطا روبه روشده است لطفا دوباره برنامه رو اجراء کنید",Toast.LENGTH_LONG).show();
                        }
                        handler.post(() -> {isLoading.postValue(false);});

                    }
                    catch (Exception e)
                    {
                        e.printStackTrace();
                        handler.post(() -> {isLoading.postValue(false);});
                    }
                });
            }
        });

        countDownTimer = new CountDownTimer(60000, 1000)
        {
            @Override
            public void onTick(long millisUntilFinished)
            {
                long secondsRemaining = millisUntilFinished / 1000;
                timercode.setText(String.valueOf(secondsRemaining));
            }

            @Override
            public void onFinish()
            {
                timerFinished();
            }
        }.start();
    }

    private void addTextWatcher(EditText currentEditText, EditText nextEditText, EditText previousEditText)
    {
        currentEditText.addTextChangedListener(new TextWatcher()
        {
            private boolean isEditing = false;

            @Override
            public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable editable)
            {
                if (isEditing) return;

                isEditing = true;

                if (editable.length() > 1)
                {
                    char lastChar = editable.charAt(editable.length() - 1);
                    editable.clear();
                    editable.append(String.valueOf(lastChar));
                }

                if (editable.length() == 1)
                {
                    nextEditText.requestFocus();
                }
                else if (editable.length() == 0)
                {
                    previousEditText.requestFocus();
                }

                if(GetCode().length()==4)
                {
                    AcceptCode.setEnabled(true);
                    AcceptCode.setBackgroundResource(R.drawable.item_button_downloadapp);
                }
                else
                {
                    AcceptCode.setEnabled(false);
                    AcceptCode.setBackgroundResource(R.drawable.item_button_downloadappdisibale);
                }

                isEditing = false;
            }
        });
    }

    private String GetCode()
    {
        String Code = Code1.getText().toString()+Code2.getText().toString()+Code3.getText().toString()+Code4.getText().toString();
        return  Code;
    }


    private void timerFinished()
    {
        timercode.setVisibility(View.GONE);
        sendagencode.setVisibility(View.VISIBLE);
    }
}
