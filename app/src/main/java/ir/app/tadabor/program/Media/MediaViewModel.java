package ir.app.tadabor.program.Media;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.API.Service.Player.APIPlayer;
import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Media.Radio;
import ir.app.tadabor.data.Media.Subject;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Tadabor.Quran.Audio;
import ir.app.tadabor.data.Tadabor.Quran.Ayeh;
import ir.app.tadabor.data.Tadabor.Quran.SurehItem;

public class MediaViewModel extends ViewModel
{
    private final MutableLiveData<ArrayList<Person>> personlist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Subject>> subjectlist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Radio>> radiolist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Media>> medialist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Media>> medialistexplorer = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Slider>> sliderlist = new MutableLiveData<>();

    //===================================================================>

    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    public LiveData<Boolean> getisLoading() {return isLoading;}

    //===================================================================>

    public void setpersonlist(ArrayList<Person> personlist) {
        this.personlist.setValue(personlist);
    }

    public LiveData<ArrayList<Person>> getpersonlist() {
        return personlist;
    }

    //===================================================================>

    public void setslider(ArrayList<Slider> sliderlist) {
        this.sliderlist.setValue(sliderlist);
    }
    public LiveData<ArrayList<Slider>> getslider() {
        return sliderlist;
    }

    //===================================================================>

    public void setsubjectlist(ArrayList<Subject> subjectlist) {
        this.subjectlist.setValue(subjectlist);
    }

    public LiveData<ArrayList<Subject>> getsubjectlist() {
        return subjectlist;
    }

    //===================================================================>

    public void setradiolist(ArrayList<Radio> radiolist) {
        this.radiolist.setValue(radiolist);
    }

    public LiveData<ArrayList<Radio>> getradiolist() {
        return radiolist;
    }

    //===================================================================>

    public void setmedialist(ArrayList<Media> medialist) {
        this.medialist.setValue(medialist);
    }

    public LiveData<ArrayList<Media>> getmedialist() {
        return medialist;
    }


    //===================================================================>

    public void setmediaexplorerlist(ArrayList<Media> medialist) {this.medialistexplorer.setValue(medialist);}

    public LiveData<ArrayList<Media>> getmediaexplorerlist() {return medialistexplorer;}

    //===================================================================>

    public  void GetData_FolderList()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APIPlayer player =new APIPlayer();

        executor.execute(() ->
        {
            try
            {
                ArrayList<Subject> subjectlist = player.GetAllFolder();

                isLoading.postValue(true);

                handler.post(() ->
                {
                    setsubjectlist(subjectlist);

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

    @SuppressLint("NewApi")
    public  void GetData_MediaList()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APIPlayer player =new APIPlayer();


        executor.execute(() ->
        {
            try
            {
                ArrayList<Media> medialist = player.GetAllMedia(1);
                ArrayList<Media> explorerItems = medialist.stream().filter(item -> item.isISSuggestion()).collect(Collectors.toCollection(ArrayList::new));

                isLoading.postValue(true);

                handler.post(() ->
                {
                    setmedialist(medialist);
                    setmediaexplorerlist(explorerItems);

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

    public  void GetData_SliderList()
    {
        ArrayList<String> Link=new ArrayList<>();
        Link.add("https://cdn.dribbble.com/userupload/6944108/file/original-41a028214ced13ffccbae9679bf970bd.jpg");
        Link.add("https://tadabor.ir/wp-content/uploads/2021/07/%D8%B7%D8%B1%D8%AD-%D9%87%D9%88%DB%8C%D8%AA%DB%8C-%D8%AB%D8%A7%D8%A8%D8%AA4.png");
        Link.add("https://tadabor.ir/wp-content/uploads/2023/06/%D8%A7%D8%B3%D9%84%D8%A7%DB%8C%D8%AF%D8%B1-%D8%B3%D8%A7%DB%8C%D8%AA-%D8%A7%D8%B2-%DB%8C%D8%A7%D8%AF-%D8%B1%D9%81%D8%AA%D9%87-%D8%AF%D9%88%D8%B1%D9%87-%D9%87%D8%A7%DB%8C-%D9%85%D8%AC%D8%A7%D8%B2%DB%8C.jpg");
        Link.add("https://tadabor.ir/wp-content/uploads/2023/08/iranciico-1402-01.jpg");
        Link.add("https://alisaboohi.com/wp-content/uploads/2022/10/%D8%A7%D8%B3%D8%AA%D8%A7%D8%AF-%D8%B9%D9%84%DB%8C-%D8%B5%D8%A8%D9%88%D8%AD%DB%8C-%D8%B4%D9%87%D8%A7%D8%AF%D8%AA-%D8%A7%D9%85%D8%A7%D9%85-%D8%B1%D8%B6%D8%A7.jpg");//4
        Link.add("https://files.namnak.com/users/en/aup/202403/208_pics/%D9%87%D9%85%D8%B3%D8%B1-%D8%AF%D9%88%D9%85-%D9%86%D8%AC%D9%85-%D8%A7%D9%84%D8%AF%DB%8C%D9%86-%D8%B4%D8%B1%DB%8C%D8%B9%D8%AA%DB%8C.jpg");//5
        Link.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQB8T2kxVPNHFcdCugsF_qJtEQgGGsjHu5ZYqXpzpq-8ZCoZytZ-dR3ON4731EPTxQMix4&usqp=CAU");//6

        ArrayList<Slider> slider=new ArrayList<>();
        slider.add(new Slider(1,Link.get(0),"کودکان کار","فرصت تحصیلی برابر برای کودکان کار سرزمینمان ایران"));
        slider.add(new Slider(2,Link.get(1),"کمک های مردی","فرصت تحصیلی برابر برای کودکان کار سرزمینمان ایران"));
        slider.add(new Slider(3,Link.get(2),"کمک به زلزله زدگان","فرصت تحصیلی برابر برای کودکان کار سرزمینمان ایران"));
        setslider(slider);
    }

    public  void GetData_PersonList()
    {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        APIPlayer player =new APIPlayer();

        executor.execute(() ->
        {
            try
            {
                ArrayList<Person> personlist = player.GetAllArtist();

                isLoading.postValue(true);

                handler.post(() ->
                {
                    setpersonlist(personlist);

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
