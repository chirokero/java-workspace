package bookstore.dto;

public class Album extends Product {

    private int tracks;
    private int PlayTimes;

    public Album(String title, String author, int price, int tracks, int playTime) {
        super(ProductType.ALBUM, title, author, price);
        this.tracks = tracks;
        this.PlayTimes = playTime;
    }

    public int getTracks() {
        return tracks;
    }

    public void setTracks(int tracks) {
        this.tracks = tracks;
    }

    public int getPlayTime() {
        return PlayTimes;
    }

    public void setPlayTime(int playTime) {
        PlayTimes = playTime;
    }

    @Override
    public String toString(){
        return super.toString() + String.format(", 트랙: %d곡, 재생시간: %d분", tracks, PlayTimes);
    }
}
