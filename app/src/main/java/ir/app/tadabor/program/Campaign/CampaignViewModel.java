package ir.app.tadabor.program.Campaign;

import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.data.Book.Sentences;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;


public class CampaignViewModel extends ViewModel
{

    //===================================================================>
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getisLoading() {return isLoading;}
    //===================================================================>
    private final MutableLiveData<ArrayList<Sentences>> ReservationList = new MutableLiveData<>();
    public LiveData<ArrayList<Sentences>> getReservationList() {return  ReservationList;}
    public void setReservationList(ArrayList<Sentences> reservationList) {this.ReservationList.postValue(reservationList);}
    public void CheckDataReservation(String UserID, String Count)
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APIBook book = new APIBook();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                ArrayList<Sentences> reservations = book.Check(UserID,Count);

                handler.post(() ->
                {
                    isLoading.postValue(false);
                    setReservationList(reservations);
                });
            }
            catch (Exception e)
            {
                handler.post(() -> { isLoading.postValue(false); });
            }
        });
    }
    public void GetDataReservation(String UserID, String Count)
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APIBook book = new APIBook();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                ArrayList<Sentences> reservations = book.Rezerv(UserID,Count);

                handler.post(() ->
                {
                    isLoading.postValue(false);
                    setReservationList(reservations);
                });
            }
            catch (Exception e)
            {
                handler.post(() -> { isLoading.postValue(false); });
            }
        });
    }
    //===================================================================>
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
}
