public abstract class ProRoom extends Room{
    public ProRoom(int numberRoom, Prices price){
        super(numberRoom, price);
    }
    public ProRoom(int numberRoom, int maxPeople, Prices price, boolean reservation){
        super(numberRoom, maxPeople, price, reservation);
    }
}
