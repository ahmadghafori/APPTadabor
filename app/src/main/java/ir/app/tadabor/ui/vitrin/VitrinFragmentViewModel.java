package ir.app.tadabor.ui.vitrin;

import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.API.Service.CallOfTheDay.APICallOfTheDay;
import ir.app.tadabor.API.Service.Stduio.APIStudio;
import ir.app.tadabor.data.Book.Sentences;
import ir.app.tadabor.data.News.HotNews;
import ir.app.tadabor.data.Studio.Campaign;

public class VitrinFragmentViewModel extends ViewModel
{
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }
    //==========================================================================================================
    private final MutableLiveData<ArrayList<Sentences>> ReservationList = new MutableLiveData<>();
    public LiveData<ArrayList<Sentences>> getReservationList() {return  ReservationList;}
    public void setReservationList(ArrayList<Sentences> reservationList) {this.ReservationList.postValue(reservationList);}
    //==========================================================================================================
    private final MutableLiveData<ArrayList<Campaign>> CampaignList = new MutableLiveData<>();
    public LiveData<ArrayList<Campaign>> getCampaignList() {return  CampaignList;}
    public void setCampaignList(ArrayList<Campaign> campaignList) {this.CampaignList.postValue(campaignList);}
    //==========================================================================================================
    private final MutableLiveData<Boolean> isread = new MutableLiveData<>();
    public LiveData<Boolean> getisread() {
        return isLoading;
    }
    public void setisread(boolean status) {this.isread.postValue(status);}
    public void SetRead(String ID)
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APIBook book = new APIBook();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                boolean status = book.Read(ID);

                handler.post(() ->
                {
                    isLoading.postValue(false);
                    setisread(status);
                });
            }
            catch (Exception e)
            {
                handler.post(() -> { isLoading.postValue(false); });
            }
        });
    }
    //==========================================================================================================
    private final MutableLiveData<ArrayList<HotNews>> NewsList = new MutableLiveData<>();
    public LiveData<ArrayList<HotNews>> getNewsList() {return  NewsList;}
    public void setNewsList(ArrayList<HotNews> newsList) {this.NewsList.postValue(newsList);}
    //==========================================================================================================
    private final MutableLiveData<Sentences> CallOfDay = new MutableLiveData<>();
    public LiveData<Sentences> getCallOfDay() {return  CallOfDay;}
    public void setCallOfDay(Sentences sentences) {this.CallOfDay.postValue(sentences);}
    //==========================================================================================================



    public void GetCampaign()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APIStudio studio = new APIStudio();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                ArrayList<Campaign> campaigns = studio.GetAllCampaign();
                campaigns.remove(1);

                handler.post(() ->
                {
                    isLoading.postValue(false);
                    setCampaignList(campaigns);
                });
            }
            catch (Exception e)
            {
                handler.post(() -> { isLoading.postValue(false); });
            }
        });
    }

    public void GetTopNews()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APIStudio studio = new APIStudio();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                ArrayList<HotNews> newslist = studio.GetTopNuews();

                handler.post(() ->
                {
                    isLoading.postValue(false);
                    setNewsList(newslist);
                });
            }
            catch (Exception e)
            {
                handler.post(() -> { isLoading.postValue(false); });
            }
        });
    }

    public void GetCallOfTheDay()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APICallOfTheDay dayliy = new APICallOfTheDay();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                Sentences sentences = dayliy.GetCallOfTheDay();

                handler.post(() ->
                {
                    isLoading.postValue(false);
                    setCallOfDay(sentences);
                });
            }
            catch (Exception e)
            {
                handler.post(() -> { isLoading.postValue(false); });
            }
        });
    }
    //==========================================================================================================
}
