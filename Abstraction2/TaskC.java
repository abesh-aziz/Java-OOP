package Abstraction2;

interface Player{
    public void play();
    public void stop();
    public void pause();
    public void reverse();
}

class CDPlayer implements Player{
    @Override
    public void play(){
        System.out.println("The CD is playing a track");
    }

     @Override
    public void stop(){
        System.out.println("The CD stopped playing the track");
    }
     @Override
    public void pause(){
        System.out.println("The CD paused the track");
    }

     @Override
    public void reverse(){
        System.out.println("The CD is reversing the track");
    }

    public void audio(){
        System.out.println("The CD can only play audio");
    }
}

class DVDPlayer implements Player{
    @Override
    public void play(){
        System.out.println("The DVD is playing a video");
    }

     @Override
    public void stop(){
        System.out.println("The DVD stopped playing the video");
    }
     @Override
    public void pause(){
        System.out.println("The DVD paused the video");
    }

     @Override
    public void reverse(){
        System.out.println("The DVD is reversing the video");
    }

    public void video(){
        System.out.println("The DVD can play both audio and video");
    }
}

public class TaskC {
    public static void main(String[] args) {
        Player p1 = new CDPlayer();
        Player p2 = new DVDPlayer();
        p1.play();
        p1.pause();
        p1.stop();
        p2.play();
        p2.pause();
        p2.stop();
        //p1.audio(); won't work
        CDPlayer c = (CDPlayer) p1;//behaving the same as inherited child classes
        c.audio();
    }
}
