package ir.app.tadabor.program.Garargah;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.API.Service.Charity.APICharity;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;
import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.Handsel.Handsel;
import ir.app.tadabor.data.Handsel.HandselSlider;


public class GarargahViewModel extends ViewModel
{
    private final MutableLiveData<ArrayList<Handsel>> handsellist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Slider>> handselslider = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    //===================================================================>

    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }
    public void sethandsellist(ArrayList<Handsel> handsellist) {
        this.handsellist.setValue(handsellist);
    }
    public LiveData<ArrayList<Handsel>> gethandsellist() {
        return handsellist;
    }

    //===================================================================>
    public void sethandselslider(ArrayList<Slider> handselslider) {
        this.handselslider.setValue(handselslider);
    }
    public LiveData<ArrayList<Slider>> gethandselslider() {
        return handselslider;
    }

    //===================================================================>
    public void GetData()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APICharity cherty =new APICharity();

        executor.execute(() -> {
            try {
                isLoading.postValue(true);
                HandselSlider handselSlider=cherty.GetCharityList();

                handler.post(() -> {
                    isLoading.postValue(false);
                    sethandsellist(handselSlider.getHandsel());
                    sethandselslider(handselSlider.getSlider());
                });

            } catch (Exception e)
            {
                e.printStackTrace();
                handler.post(() -> {
                    isLoading.postValue(false);
                });
            }
        });
    }
}
