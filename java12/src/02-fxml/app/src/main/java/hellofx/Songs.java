package hellofx;

import java.util.List;

public class Songs {

    private String name;
    private String artist;
    private String user;
    private String url;
    private String tags;

    public Songs(String name, String artist, String user, String url, String tags) {
        this.name = name;
        this.artist = artist;
        this.user = user;
        this.url = url;
        this.tags = tags;
    }

    public Songs() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        return "Songs{" +
                "name='" + name + '\'' +
                "\n, artist='" + artist + '\'' +
                "\n, user='" + user + '\'' +
                "\n, url='" + url + '\'' +
                "\n, tags=" + tags +
                '}';
    }
}

