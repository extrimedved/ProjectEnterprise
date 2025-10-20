public class EconomyRoom extends Room{
    public EconomyRoom(int numberRoom){
        super(numberRoom, Prices.EconomyRoomPrice);
    }
    public EconomyRoom(int numberRoom, int maxPeople, boolean reservation){
        super(numberRoom, maxPeople, Prices.EconomyRoomPrice, reservation);
    }
    
}
