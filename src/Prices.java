public enum Prices {
    EconomyRoomPrice(1000),
    StandardRoomPrice(4000),
    LuxRoomPrice(15000),
    UltraLuxRoomPrice(25000);

    final int price;

    Prices(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

}
