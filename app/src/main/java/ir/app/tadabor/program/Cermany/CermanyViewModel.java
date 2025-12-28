package ir.app.tadabor.program.Cermany;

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

import ir.app.tadabor.API.CustomProgressDialog;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class CermanyViewModel extends ViewModel
{
    private final MutableLiveData<ArrayList<CermanyItem>> cermanylistdata = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<CermanyItem>> cermanylistarchive = new MutableLiveData<>();
    private final MutableLiveData<CermanyDetails> ceremonyDetails = new MutableLiveData<>();
    private MutableLiveData<ArrayList<CermanyItem>> cermanylistfilter = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<CermanySlider>> cermanyslider = new MutableLiveData<>();

    //===================================================================>

    private final MutableLiveData<Boolean> likedLiveData = new MutableLiveData<>();

    public void setLiked(boolean liked) {
        likedLiveData.setValue(liked);
    }

    public LiveData<Boolean> getLiked() {
        return likedLiveData;
    }

    //===================================================================>
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }
    public void setcermanylist(ArrayList<CermanyItem> cermanylist) {
        cermanylistdata.postValue(cermanylist);
    }
    public LiveData<ArrayList<CermanyItem>> getcermanylist() {
        return cermanylistdata;
    }

    //===================================================================>
    public  void ffiltercermany(String query)
    {
        ArrayList<CermanyItem> originalList = cermanylistdata.getValue();
        if (originalList == null) return;

        ArrayList<CermanyItem> filteredList = new ArrayList<CermanyItem>();
        for (CermanyItem item : originalList)
        {
            try
            {
                if (item.getTitle().replace(" ","").toLowerCase().contains(query.replace(" ","").toLowerCase()))
                {
                    filteredList.add(item);
                }

                if (item.getDescription().replace(" ","").toLowerCase().contains(query.replace(" ","").toLowerCase()))
                {
                    filteredList.add(item);
                }
            } catch (Exception e) {}
        }

        cermanylistfilter.setValue(filteredList);
    }
    public LiveData<ArrayList<CermanyItem>> getfiltercermany() {
        return cermanylistfilter;
    }

    //===================================================================>
    private final MutableLiveData<Boolean> isLoadingdetals = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingdetalsState() {
        return isLoadingdetals;
    }
    public void setcermanydetals(CermanyDetails cermany) {
        ceremonyDetails.postValue(cermany);
    }
    public LiveData<CermanyDetails> getcermanydetals() {
        return ceremonyDetails;
    }
    //===================================================================>
    public LiveData<ArrayList<CermanyItem>> getarchivecermany() {
        ArrayList<CermanyItem> originalList = cermanylistdata.getValue();
        if (originalList == null) return null;

        ArrayList<CermanyItem> filteredList = new ArrayList<CermanyItem>();
        for (CermanyItem item : originalList)
        {
            try
            {
                if (item.isArchive())
                {
                    filteredList.add(item);
                }
            } catch (Exception e) {}
        }

        cermanylistfilter.setValue(filteredList);

        return cermanylistfilter;
    }

    //===================================================================>
    public void setcermanyslider(ArrayList<CermanySlider> cermanyslider) {
        this.cermanyslider.postValue(cermanyslider);
    }
    public LiveData<ArrayList<CermanySlider>> getcermanyslider() {
        return cermanyslider;
    }

    //===================================================================>

    public void SaveCermony(int index,boolean status)
    {
        cermanylistdata.getValue().get(index).setArchive(status);
    }

    public void LikeCermony(int index,boolean status)
    {
        cermanylistdata.getValue().get(index).setFavorite(status);
    }

    //===================================================================>

    public void GetArchiveList(){

    }

    public void getcermanydetails(int position)
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APICermany cermanyapi = new APICermany();

        executor.execute(() -> {
            try
            {
                isLoadingdetals.postValue(true);

                CermanyItem item=getcermanylist().getValue().get(position);

                int Status = 0;
                if(item.isCommingsoon())
                    Status = 1;
                if(item.isLive())
                    Status = 2;

                CermanyDetails cermany = cermanyapi.GetCermanyDetails(item.getID(),Status);

                handler.post(() -> {
                    isLoadingdetals.postValue(false);
                    ceremonyDetails.postValue(cermany);
                });

            }
            catch (Exception e)
            {
                e.printStackTrace();
                handler.post(() -> {
                    isLoadingdetals.postValue(false);
                });
            }
        });
    }

    public void GetData()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APICermany cermany = new APICermany();

        executor.execute(() -> {
            try
            {
                isLoading.postValue(true);
                ArrayList<CermanySlider> sliderlist = cermany.GetCermanySliderList();
                ArrayList<CermanyItem> cermanylist = cermany.GetCermanyList();

                handler.post(() -> {
                    isLoading.postValue(false);
                    cermanyslider.postValue(sliderlist);
                    cermanylistdata.postValue(cermanylist);
                });

            }
            catch (Exception e)
            {
                e.printStackTrace();
                handler.post(() -> {
                    isLoading.postValue(false);
                });
            }
        });
    }
}
