package ir.app.tadabor.program.Shop;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.General.Tag;
import ir.app.tadabor.data.Handsel.Handsel;
import ir.app.tadabor.data.Product.HotProduct;
import ir.app.tadabor.data.Shops.Product;
import ir.app.tadabor.data.Shops.ProductGroup;
import ir.app.tadabor.data.Shops.ReportSales;


public class ShopViewModel extends ViewModel
{
    private final MutableLiveData<ArrayList<HotProduct>> productlist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<Slider>> sliderlist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<ReportSales>> reportsaleslist = new MutableLiveData<>();
    private final MutableLiveData<ArrayList<ProductGroup>> productgrouplist = new MutableLiveData<>();

    public ShopViewModel()
    {
        GetData();
    }

    //===================================================================>
    public void setproductlist(ArrayList<HotProduct> productlist) {
        this.productlist.setValue(productlist);
    }
    public LiveData<ArrayList<HotProduct>> getproductlist() {
        return productlist;
    }

    //===================================================================>

    public void setreportsales(ArrayList<ReportSales> reportsaleslist) {
        this.reportsaleslist.setValue(reportsaleslist);
    }
    public LiveData<ArrayList<ReportSales>> getreportsales() {
        return reportsaleslist;
    }

    //===================================================================>

    public void setproductgrouplist(ArrayList<ProductGroup> productgrouplist) {
        this.productgrouplist.setValue(productgrouplist);
    }
    public LiveData<ArrayList<ProductGroup>> getproductgrouplist() {
        return productgrouplist;
    }

    //===================================================================>
    public void setslider(ArrayList<Slider> sliderlist) {
        this.sliderlist.setValue(sliderlist);
    }
    public LiveData<ArrayList<Slider>> getslider() {
        return sliderlist;
    }

    //===================================================================>
    private  void GetData()
    {
        ArrayList<String> Link=new ArrayList<>();
        Link.add("https://cdn.dribbble.com/userupload/6944108/file/original-41a028214ced13ffccbae9679bf970bd.jpg");
        Link.add("https://tadabor.ir/wp-content/uploads/2021/07/%D8%B7%D8%B1%D8%AD-%D9%87%D9%88%DB%8C%D8%AA%DB%8C-%D8%AB%D8%A7%D8%A8%D8%AA4.png");
        Link.add("https://tadabor.ir/wp-content/uploads/2023/06/%D8%A7%D8%B3%D9%84%D8%A7%DB%8C%D8%AF%D8%B1-%D8%B3%D8%A7%DB%8C%D8%AA-%D8%A7%D8%B2-%DB%8C%D8%A7%D8%AF-%D8%B1%D9%81%D8%AA%D9%87-%D8%AF%D9%88%D8%B1%D9%87-%D9%87%D8%A7%DB%8C-%D9%85%D8%AC%D8%A7%D8%B2%DB%8C.jpg");
        Link.add("https://tadabor.ir/wp-content/uploads/2023/08/iranciico-1402-01.jpg");

        ArrayList<HotProduct> hotproductlist=new ArrayList<>();
        ArrayList<Tag> taglist=new ArrayList<>();

        taglist.clear();
        taglist.add(new Tag(1,"تست 1"));
        taglist.add(new Tag(1,"تست 1"));
        taglist.add(new Tag(1,"تست 1"));
        hotproductlist.add(new HotProduct(1,Link.get(0),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 2"));
        taglist.add(new Tag(1,"تست 2"));
        taglist.add(new Tag(1,"تست 2"));
        hotproductlist.add(new HotProduct(1,Link.get(1),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 3"));
        taglist.add(new Tag(1,"تست 3"));
        taglist.add(new Tag(1,"تست 3"));
        hotproductlist.add(new HotProduct(1,Link.get(2),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 4"));
        taglist.add(new Tag(1,"تست 4"));
        taglist.add(new Tag(1,"تست 4"));
        hotproductlist.add(new HotProduct(1,Link.get(3),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        hotproductlist.add(new HotProduct(1,Link.get(0),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 1"));
        taglist.add(new Tag(1,"تست 1"));
        taglist.add(new Tag(1,"تست 1"));
        hotproductlist.add(new HotProduct(1,Link.get(0),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 2"));
        taglist.add(new Tag(1,"تست 2"));
        taglist.add(new Tag(1,"تست 2"));
        hotproductlist.add(new HotProduct(1,Link.get(1),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 3"));
        taglist.add(new Tag(1,"تست 3"));
        taglist.add(new Tag(1,"تست 3"));
        hotproductlist.add(new HotProduct(1,Link.get(2),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 4"));
        taglist.add(new Tag(1,"تست 4"));
        taglist.add(new Tag(1,"تست 4"));
        hotproductlist.add(new HotProduct(1,Link.get(3),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        hotproductlist.add(new HotProduct(1,Link.get(0),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        hotproductlist.add(new HotProduct(1,Link.get(0),taglist));

        taglist.clear();
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        taglist.add(new Tag(1,"تست 5"));
        hotproductlist.add(new HotProduct(1,Link.get(0),taglist));

        setproductlist(hotproductlist);

        ArrayList<Slider> slider=new ArrayList<>();
        slider.add(new Slider(1,Link.get(0),"کودکان کار","فرصت تحصیلی برابر برای کودکان کار سرزمینمان ایران"));
        slider.add(new Slider(2,Link.get(1),"کمک های مردی","فرصت تحصیلی برابر برای کودکان کار سرزمینمان ایران"));
        slider.add(new Slider(3,Link.get(2),"کمک به زلزله زدگان","فرصت تحصیلی برابر برای کودکان کار سرزمینمان ایران"));
        setslider(slider);


        ArrayList<ProductGroup> productgrouplist=new ArrayList<>();
        productgrouplist.add(new ProductGroup(1,"دسته 1",Link.get(0)));
        productgrouplist.add(new ProductGroup(1,"دسته 2",Link.get(1)));
        productgrouplist.add(new ProductGroup(1,"دسته 3",Link.get(2)));
        productgrouplist.add(new ProductGroup(1,"دسته 4",Link.get(3)));
        productgrouplist.add(new ProductGroup(1,"دسته 5",Link.get(0)));
        productgrouplist.add(new ProductGroup(1,"دسته 6",Link.get(0)));
        productgrouplist.add(new ProductGroup(1,"دسته 1",Link.get(0)));
        productgrouplist.add(new ProductGroup(1,"دسته 2",Link.get(1)));
        productgrouplist.add(new ProductGroup(1,"دسته 3",Link.get(2)));
        productgrouplist.add(new ProductGroup(1,"دسته 4",Link.get(3)));
        productgrouplist.add(new ProductGroup(1,"دسته 5",Link.get(3)));
        productgrouplist.add(new ProductGroup(1,"دسته 6",Link.get(1)));
        productgrouplist.add(new ProductGroup(1,"دسته 1",Link.get(2)));
        productgrouplist.add(new ProductGroup(1,"دسته 2",Link.get(3)));
        productgrouplist.add(new ProductGroup(1,"دسته 3",Link.get(3)));
        productgrouplist.add(new ProductGroup(1,"دسته 4",Link.get(2)));
        productgrouplist.add(new ProductGroup(1,"دسته 5",Link.get(2)));
        productgrouplist.add(new ProductGroup(1,"دسته 6",Link.get(1)));
        productgrouplist.add(new ProductGroup(1,"دسته 4",Link.get(0)));
        productgrouplist.add(new ProductGroup(1,"دسته 5",Link.get(1)));
        productgrouplist.add(new ProductGroup(1,"دسته 6",Link.get(2)));
        productgrouplist.add(new ProductGroup(1,"دسته 4",Link.get(3)));
        productgrouplist.add(new ProductGroup(1,"دسته 5",Link.get(1)));
        productgrouplist.add(new ProductGroup(1,"دسته 6",Link.get(0)));
        setproductgrouplist(productgrouplist);

        ArrayList<ReportSales> reportslaselist=new ArrayList<>();
        reportslaselist.add(new ReportSales(1,true,false,false,2,"1403/08/10",5000000));
        reportslaselist.add(new ReportSales(1,false,true,false,2,"1403/08/10",5000000));
        reportslaselist.add(new ReportSales(1,false,false,true,2,"1403/08/10",5000000));
        reportslaselist.add(new ReportSales(1,false,false,true,2,"1403/08/10",5000000));
        reportslaselist.add(new ReportSales(1,false,true,false,2,"1403/08/10",5000000));
        setreportsales(reportslaselist);

    }
}
