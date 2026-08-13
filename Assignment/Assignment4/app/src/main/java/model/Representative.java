package model;

public class Representative {
    private String nameOffice;
    private String nameOfficial;
    private Address[] address;
    private String party;
    private String[] phone;
    private String[] url;
    private String image;
    private String[] email;
    private Channel[] channels;

    public Representative() {
    }

    public Representative(String nameOffice, String nameOfficial, Address[] address, String party, String[] phone, String[] url, String image, String[] email, Channel[] channels) {
        this.nameOffice = nameOffice;
        this.nameOfficial = nameOfficial;
        this.address = address;
        this.party = party;
        this.phone = phone;
        this.url = url;
        this.image = image;
        this.email = email;
        this.channels = channels;
    }

    public String getNameOffice() {
        return nameOffice;
    }

    public void setNameOffice(String nameOffice) {
        this.nameOffice = nameOffice;
    }

    public String getNameOfficial() {
        return nameOfficial;
    }

    public void setNameOfficial(String nameOfficial) {
        this.nameOfficial = nameOfficial;
    }

    public Address[] getAddress() {
        return address;
    }

    public void setAddress(Address[] address) {
        this.address = address;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String[] getPhone() {
        return phone;
    }

    public void setPhone(String[] phone) {
        this.phone = phone;
    }

    public String[] getUrl() {
        return url;
    }

    public void setUrl(String[] url) {
        this.url = url;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String[] getEmail() {
        return email;
    }

    public void setEmail(String[] email) {
        this.email = email;
    }

    public Channel[] getChannels() {
        return channels;
    }

    public void setChannels(Channel[] channels) {
        this.channels = channels;
    }
}
