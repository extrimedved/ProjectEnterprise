import java.util.Random;

public abstract class Room {
    private int numberRoom;
    private int maxPeople;
    private Prices price;
    private boolean reservation;

    public Room (int numberRoom, Prices price){
        Random random = new Random();
        this.numberRoom = numberRoom;
        this.maxPeople = random.nextInt(10);
        this.price = price;
        reservation = false;
    }
    public Room (int numberRoom, int maxPeople, Prices price, boolean reservation){
        this.numberRoom = numberRoom;
        this.maxPeople = maxPeople;
        this.price = price;
        this.reservation = reservation;
    }
    public int getNumberRoom() {
        return numberRoom;
    }
    public int getMaxPeople() {
        return maxPeople;
    }
    public Prices getPrice() {
        return price;
    }
    public boolean getReservation(){
        return reservation;
    }
    public void updateReservation(boolean reservation){
        this.reservation = reservation;
    }
}
