package ir.app.tadabor.data.Winner;

import org.json.JSONException;
import org.json.JSONObject;

public class Winners
{
    private int ID;
    private int IDGift;
    private int IdMatchContact;
    private int Index;
    private String Datetime_Shamsi;
    private String Datetime_Miladi;
    private String GiftName;
    private String PositionName;
    private String MatchContactName;

    public Winners(int ID, int IDGift, int idMatchContact, int index, String datetime_Shamsi, String datetime_Miladi, String giftName, String positionName, String matchContactName) {
        this.ID = ID;
        this.IDGift = IDGift;
        IdMatchContact = idMatchContact;
        Index = index;
        Datetime_Shamsi = datetime_Shamsi;
        Datetime_Miladi = datetime_Miladi;
        GiftName = giftName;
        PositionName = positionName;
        MatchContactName = matchContactName;
    }

    public Winners(JSONObject jsonObject) throws JSONException {

        this.ID = jsonObject.getInt("id");
        this.IDGift = jsonObject.getInt("idmatchLotteryGift");
        this.IdMatchContact = jsonObject.getInt("idMatchContact");
        this.Index = jsonObject.getInt("index");
        this.Datetime_Shamsi = jsonObject.getString("datetime_Shamsi");
        this.Datetime_Miladi = jsonObject.getString("datetime_Miladi");
        this.GiftName = jsonObject.getString("giftName");
        this.PositionName = jsonObject.getString("positionName");
        this.MatchContactName = jsonObject.getString("matchContactName");
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getIDGift() {
        return IDGift;
    }

    public void setIDGift(int IDGift) {
        this.IDGift = IDGift;
    }

    public int getIdMatchContact() {
        return IdMatchContact;
    }

    public void setIdMatchContact(int idMatchContact) {
        IdMatchContact = idMatchContact;
    }

    public int getIndex() {
        return Index;
    }

    public void setIndex(int index) {
        Index = index;
    }

    public String getDatetime_Shamsi() {
        return Datetime_Shamsi;
    }

    public void setDatetime_Shamsi(String datetime_Shamsi) {
        Datetime_Shamsi = datetime_Shamsi;
    }

    public String getDatetime_Miladi() {
        return Datetime_Miladi;
    }

    public void setDatetime_Miladi(String datetime_Miladi) {
        Datetime_Miladi = datetime_Miladi;
    }

    public String getGiftName() {
        return GiftName;
    }

    public void setGiftName(String giftName) {
        GiftName = giftName;
    }

    public String getPositionName() {
        return PositionName;
    }

    public void setPositionName(String positionName) {
        PositionName = positionName;
    }

    public String getMatchContactName() {
        return MatchContactName;
    }

    public void setMatchContactName(String matchContactName) {
        MatchContactName = matchContactName;
    }
}
