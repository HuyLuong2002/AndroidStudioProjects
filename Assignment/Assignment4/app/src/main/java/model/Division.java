package model;

public class Division {
    private String ocdId;
    private String ocdName;

    public Division() {
    }

    public Division(String ocdId, String ocdName) {
        this.ocdId = ocdId;
        this.ocdName = ocdName;
    }

    public String getOcdId() {
        return ocdId;
    }

    public void setOcdId(String ocdId) {
        this.ocdId = ocdId;
    }

    public String getOcdName() {
        return ocdName;
    }

    public void setOcdName(String ocdName) {
        this.ocdName = ocdName;
    }
}
