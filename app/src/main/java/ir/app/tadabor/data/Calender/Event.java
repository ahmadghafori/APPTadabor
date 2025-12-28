package ir.app.tadabor.data.Calender;

import org.json.JSONException;
import org.json.JSONObject;

public class Event
{
    public String name;
    public String day;
    public String month;
    public String year;
    public String dateMiladi;
    public String dateGhamari;
    public String dateShamsi;
    public String monthName;
    public boolean isHoliday;

    public  Event(JSONObject jsonObject) throws JSONException {
        name = jsonObject.getString("name");
        day = jsonObject.getString("day");
        month = jsonObject.getString("month");
        year = jsonObject.getString("year");
        dateMiladi = jsonObject.getString("dateMiladi");
        dateGhamari = jsonObject.getString("dateGhamari");
        dateShamsi = jsonObject.getString("dateShamsi");
        monthName = jsonObject.getString("monthName");
        isHoliday = jsonObject.getBoolean("isHoliday");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getDateMiladi() {
        return dateMiladi;
    }

    public void setDateMiladi(String dateMiladi) {
        this.dateMiladi = dateMiladi;
    }

    public String getDateGhamari() {
        return dateGhamari;
    }

    public void setDateGhamari(String dateGhamari) {
        this.dateGhamari = dateGhamari;
    }

    public String getDateShamsi() {
        return dateShamsi;
    }

    public void setDateShamsi(String dateShamsi) {
        this.dateShamsi = dateShamsi;
    }

    public String getMonthName() {
        return monthName;
    }

    public void setMonthName(String monthName) {
        this.monthName = monthName;
    }

    public boolean isHoliday() {
        return isHoliday;
    }

    public void setHoliday(boolean holiday) {
        isHoliday = holiday;
    }
}
