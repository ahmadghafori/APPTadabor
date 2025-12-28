    package ir.app.tadabor.program.Tadabor.Quran;

import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.gson.Gson;

import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.UnsafeOkHttpClient;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Tadabor.Quran.Audio;
import ir.app.tadabor.data.Tadabor.Quran.AudioAyeh;
import ir.app.tadabor.data.Tadabor.Quran.AudioWord;
import ir.app.tadabor.data.Tadabor.Quran.Ayeh;
import ir.app.tadabor.data.Tadabor.Quran.Sureh;
import ir.app.tadabor.data.Tadabor.Quran.SurehItem;
import ir.app.tadabor.data.Tadabor.Quran.SurehLoc;
import ir.app.tadabor.data.Tadabor.Quran.Word;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class QuranViewModel extends ViewModel
{
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }

    //===================================================================>
    private final MutableLiveData<ArrayList<Sureh>> SurehList = new MutableLiveData<>();
    public void setsurehlist(ArrayList<Sureh> SurehList) {this.SurehList.setValue(SurehList);}
    public LiveData<ArrayList<Sureh>> getsurehlist() {return SurehList;}
    public Sureh getsureh(int position)
    {
        Sureh item=getsurehlist().getValue().get(position);
        if (item == null) return null;
        return item;
    }

    //===================================================================>
    private final MutableLiveData<Boolean> isLoadingAyeh = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingAyehState() {
        return isLoadingAyeh;
    }
    private final MutableLiveData<ArrayList<Ayeh>> AyehList = new MutableLiveData<>();
    public void setAyehList(ArrayList<Ayeh> AyehList) {this.AyehList.setValue(AyehList);}
    public LiveData<ArrayList<Ayeh>> getAyehList() {return AyehList;}
    public void clearAyehList()
    {
        AyehList.postValue(new ArrayList<>());
    }
    public void GetDataAyeh(long IDSureh,int From,int To)
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APIBook book = new APIBook();

        executor.execute(() ->
        {
            try
            {
                isLoadingAyeh.postValue(true);
                SurehItem surehItem = book.GetAyehList(IDSureh,From,To, Integer.parseInt(Pipline.UserID));
                ArrayList<Ayeh> ayehList = surehItem.getListayeh();
                Audio audio = surehItem.getAudio();

                handler.post(() ->
                {
                    AyehList.postValue(ayehList);
                    AudioLive.postValue(audio);
                    isLoadingAyeh.postValue(false);
                });
            }
            catch (Exception e)
            {
                e.printStackTrace();
                handler.post(() ->
                {
                    isLoadingAyeh.postValue(false);
                });
            }
        });
    }

    //===================================================================>
    private final MutableLiveData<Boolean> isLoadingDownloadAduio = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingDownloadAduio() { return isLoadingDownloadAduio;}
    private final MutableLiveData<Audio> AudioLive = new MutableLiveData<>();
    public void setAudio(Audio audio) {this.AudioLive.setValue(audio);}
    public MutableLiveData<Audio> getAudio() {return AudioLive;}

    //====================================================================================================>
    public  void  GetData()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APIBook book = new APIBook();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                ArrayList<Sureh> surehlist = book.GetSurehListReport(2);

                handler.post(() ->
                {
                    SurehList.postValue(surehlist);
                    isLoading.postValue(false);
                });
            }
            catch (Exception e)
            {
                e.printStackTrace();
                handler.post(() ->
                {
                    isLoading.postValue(false);
                });
            }
        });
    }
}
