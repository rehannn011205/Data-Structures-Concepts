package Data_Structures_Concepts;

import java.util.ArrayList;
import java.util.List;

public class Observer_Pattern {
    static void main() {
        YoutubeChannel y1 = new YoutubeChannel();
        y1.videos.add(new Video("cooking chicken",100));
        y1.videos.add(new Video("Play football",200));
        YoutubeChannel y2 = new YoutubeChannel();
        y2.videos.add(new Video("cooking chicken",100));
        y2.videos.add(new Video("Play football",200));

        User user1 = new User(y1,"Rehan");
        User user2 = new User(y1,"Tahura");
        User user3 = new User(y2,"Anisa");

        y1.observers.add(user1);
        y1.observers.add(user3);
        y2.observers.add(user2);

        y1.addVideo(new Video("how to play?",150));
    }
}

interface Observable{
    void notifyObservers();
    void addObserver(Observer ob);
    void removeObserver(Observer ob);
}
interface Observer{
    void update();
}

class Video{
    private String title;
    private long length;

    public Video(){}

    public Video(String title, long length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getLength() {
        return length;
    }

    public void setLength(long length) {
        this.length = length;
    }
}

class YoutubeChannel implements Observable{
    List<Observer> observers = new ArrayList<>();
    List<Video> videos = new ArrayList<>();

    public void addVideo(Video v){
        videos.add(v);
        System.out.println("video added");
        notifyObservers();
    }
    public void removeVideo(Video v){
        int idx = -1;
        for(int i=0;i<videos.size();i++){
            if(videos.get(i).equals(v)){
                idx = i;
                break;
            }
        }
        if(idx!=-1) videos.remove(idx);
    }
    public void addObserver(Observer ob){
        observers.add(ob);
    }
    public void removeObserver(Observer ob){
        int idx = -1;
        for(int i=0;i<observers.size();i++){
            if(observers.get(i).equals(ob)){
                idx = i;
                break;
            }
        }
        if(idx!=-1) videos.remove(idx);
    }
    public void notifyObservers(){
        System.out.println("notifying users !");
        for(Observer ob : observers){
            ob.update();
        }
    }
}

class User implements Observer{
    private Observable observable;
    private String name;
    public User(Observable observable,String name){
        this.observable = observable;
        this.name = name;
    }
    public void update(){
        System.out.println("currently in user !!");
        System.out.println("user - "+name+" is notified !!");
    }
}
