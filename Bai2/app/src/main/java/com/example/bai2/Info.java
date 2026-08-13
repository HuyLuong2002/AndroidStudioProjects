package com.example.bai2;

public class Info {
    private String Title;
    private String Description;
    private String Link;

    public String getLink() {
        return Link;
    }

    public void setLink(String link) {
        Link = link;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public Info(String title, String description, String link) {
        Title = title;
        Description = description;
        Link = link;
    }
}
