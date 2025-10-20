public class StandardRoom extends ProRoom{
    public StandardRoom(int numberRoom){
        super(numberRoom, Prices.StandardRoomPrice);
    }
    public StandardRoom(int numberRoom, int maxPeople, boolean reservation){
        super(numberRoom, maxPeople, Prices.StandardRoomPrice, reservation);
    }
}
