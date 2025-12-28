package ir.app.tadabor.data.Usermanagement;

import org.json.JSONObject;

public class LoginUserPhone
{
    private int id;
    private int idPerson;
    private String username;
    private String password;
    private int unixTimeLastSeen;
    private boolean status;
    private int code;
    private String actor;
    private int errorCode;
    private String systemMessage;
    private  String message;

    public LoginUserPhone()
    {

    }

    public LoginUserPhone(JSONObject jsonObject)
    {
        this.errorCode = jsonObject.optInt("erroCode");
        this.systemMessage = jsonObject.optString("systemMessage");
        this.message = jsonObject.optString("message");

        JSONObject dataObject = jsonObject.optJSONObject("data");
        if (dataObject != null) {
            this.id = dataObject.optInt("id");
            this.idPerson = dataObject.optInt("idPerson");
            this.username = dataObject.optString("username");
            this.password = dataObject.optString("password");
            this.unixTimeLastSeen = dataObject.optInt("unixTimeLastSeen");
            this.status = dataObject.optBoolean("status");
            this.code = dataObject.optInt("code");
            this.actor = dataObject.optString("actor");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getUnixTimeLastSeen() {
        return unixTimeLastSeen;
    }

    public void setUnixTimeLastSeen(int unixTimeLastSeen) {
        this.unixTimeLastSeen = unixTimeLastSeen;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getSystemMessage() {
        return systemMessage;
    }

    public void setSystemMessage(String systemMessage) {
        this.systemMessage = systemMessage;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
