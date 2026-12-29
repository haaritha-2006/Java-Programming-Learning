package DAY6;

interface MusicPlayer{
    public void playMusic();
}
interface Camera{
    public void photo();
}
class SmartPhone implements MusicPlayer,Camera{
    public void playMusic(){
        System.out.println("Playing song-shape of you");
    }
    public void photo(){
        System.out.println("Say cheese-taking a photo");
    }
}
public class MultipleInheritInterface {
    public static void main(String[] args) {
        SmartPhone s=new SmartPhone();
        s.playMusic();
        s.photo();
    }
}
