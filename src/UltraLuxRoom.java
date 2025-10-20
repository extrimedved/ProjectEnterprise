public class UltraLuxRoom extends LuxRoom{
    public UltraLuxRoom(int numberRoom){
        super(numberRoom, Prices.UltraLuxRoomPrice);
    }
    public UltraLuxRoom(int numberRoom, int maxPeople, boolean reservation){
        super(numberRoom, maxPeople, Prices.UltraLuxRoomPrice, reservation);
    }
}
