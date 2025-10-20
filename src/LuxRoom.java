public class LuxRoom extends ProRoom{
    public LuxRoom(int numberRoom){
        super(numberRoom, Prices.LuxRoomPrice);
    }
    public LuxRoom(int numberRoom, int maxPeople, boolean reservation){
        super(numberRoom, maxPeople, Prices.LuxRoomPrice, reservation);
    }

    public LuxRoom(int numberRoom, Prices price) {
        super(numberRoom, price);
    }

    public LuxRoom(int numberRoom, int maxPeople, Prices price, boolean reservation) {
        super(numberRoom, maxPeople, price, reservation);
    }
}
