package ir.app.tadabor;

import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Update.APIUpdate;
import ir.app.tadabor.data.Update.UpdateInfo;

public class SplashViewModel extends ViewModel
{
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }
    //==========================================================================================================
    private final MutableLiveData<UpdateInfo> updateinfo = new MutableLiveData<>();
    public LiveData<UpdateInfo> getUpdateInfo() {return  updateinfo;}
    public void setUpdateInfo(UpdateInfo updateinfo) {this.updateinfo.postValue(updateinfo);}
    public void GetDataUpdate()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        APIUpdate update = new APIUpdate();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                UpdateInfo updateinfo = update.GetLastUpdate();

                handler.post(() -> {
                    isLoading.postValue(false);
                    setUpdateInfo(updateinfo);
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
