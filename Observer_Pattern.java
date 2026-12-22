package Data_Structures_Concepts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Observer_Pattern {
    public static void main(String[] args) {
        YoutubeChannel y1 = new YoutubeChannel("TechWithRehan");
        y1.addVideo(new Video("cooking chicken", 100));
        y1.addVideo(new Video("Play football", 200));

        YoutubeChannel y2 = new YoutubeChannel("DailyShorts");
        y2.addVideo(new Video("cooking chicken", 100));

        Observer user1 = new User("Rehan");
        Observer user2 = new User("Tahura");
        Observer user3 = new User("Anisa");

        y1.addObserver(user1);
        y1.addObserver(user3);
        y2.addObserver(user2);

        y1.addVideo(new Video("how to play?", 150));
        y1.removeObserver(user3);
        y1.addVideo(new Video("Java Observer Guide", 300));
    }
}

interface Observable {
    void addObserver(Observer ob);
    void removeObserver(Observer ob);
    void notifyObservers(Video latestVideo);
}

interface Observer {
    void update(String channelName, Video latestVideo);
}

class Video {
    private final String title;
    private final long length;

    public Video(String title, long length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public long getLength() {
        return length;
    }
}

class YoutubeChannel implements Observable {
    private final String name;
    private final List<Observer> observers = new ArrayList<>();
    private final List<Video> videos = new ArrayList<>();

    public YoutubeChannel(String name) {
        this.name = name;
    }

    public void addVideo(Video v) {
        videos.add(v);
        System.out.println("[" + name + "] Video added: " + v.getTitle());
        notifyObservers(v);
    }

    public void removeVideo(Video v) {
        videos.remove(v);
    }

    public List<Video> getVideos() {
        return Collections.unmodifiableList(videos);
    }

    @Override
    public void addObserver(Observer ob) {
        if (ob != null && !observers.contains(ob)) {
            observers.add(ob);
        }
    }

    @Override
    public void removeObserver(Observer ob) {
        observers.remove(ob);
    }

    @Override
    public void notifyObservers(Video latestVideo) {
        System.out.println("[" + name + "] Notifying users...");
        for (Observer ob : List.copyOf(observers)) {
            ob.update(name, latestVideo);
        }
    }
}

class User implements Observer {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String channelName, Video latestVideo) {
        System.out.println("User " + name + " notified: [" + channelName + "] uploaded \"" + latestVideo.getTitle() + "\"");
    }
}