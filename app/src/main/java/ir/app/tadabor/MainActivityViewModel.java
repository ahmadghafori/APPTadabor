package ir.app.tadabor;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Calender.APIClender;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.API.Service.Person.APIPerson;
import ir.app.tadabor.API.Service.User.APILogin;
import ir.app.tadabor.data.Calender.Event;
import ir.app.tadabor.data.Cermany.HotCermany;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Usermanagement.PersonProfile;

public class MainActivityViewModel extends ViewModel
{
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getLoadingState() {
        return isLoading;
    }
    //==========================================================================================================
    private final MutableLiveData<ArrayList<HotCermany>> sliderlist = new MutableLiveData<>();
    public LiveData<ArrayList<HotCermany>> getSliderList() {return  sliderlist;}
    public void setSliderlist(ArrayList<HotCermany> sliderlist) {this.sliderlist.postValue(sliderlist);}

    //==========================================================================================================
    private final MutableLiveData<ArrayList<Event>> event = new MutableLiveData<>();
    public LiveData<ArrayList<Event>> geteventlist() {return  event;}
    public void setEventlist(ArrayList<Event> events) {this.event.postValue(events);}
    //==========================================================================================================

    public void GetDataSlider(int UserID)
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APICermany cermany = new APICermany();
        APIClender clender = new APIClender();
        APIPerson person = new APIPerson();
        APILogin user = new APILogin();

        executor.execute(() ->
        {
            try
            {
                isLoading.postValue(true);
                ArrayList<HotCermany> hotcermany = cermany.GetStoryList(UserID);

                user.CreateSession();

                PersonProfile profile = person.GetPerson(Pipline.PersonID);
                Pipline.profile = profile;

                ArrayList<Event> even = clender.GetEvent();

                handler.post(() -> {
                    isLoading.postValue(false);
                    setSliderlist(hotcermany);
                    setEventlist(even);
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
