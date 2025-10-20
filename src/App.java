public class App {
    public static void main(String[] args) {
        LuxRoomServiceRealization<UltraLuxRoom> ultraLuxRoomService = new LuxRoomServiceRealization<UltraLuxRoom>();

        UltraLuxRoom ultraLuxRoom1 = new UltraLuxRoom(305);
        UltraLuxRoom ultraLuxRoom2 = new UltraLuxRoom(103, 5, false);
        EconomyRoom economyRoom = new EconomyRoom(105);

        System.out.println("Вызываем метод для чистки комнаты у двух классов: ");
        ultraLuxRoomService.clean(ultraLuxRoom1);
        ultraLuxRoomService.clean(ultraLuxRoom2);

        System.out.println("Пытаемся бронировать комнату, а после забронировать ее еще раз:");
        ultraLuxRoomService.reserve(ultraLuxRoom2);
        try{
            ultraLuxRoomService.reserve(ultraLuxRoom2);
        }
        catch(RoomReservedException e){
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println("Пробуем освободить занятую комнату и освобожденную: ");
        ultraLuxRoomService.free(ultraLuxRoom2);
        ultraLuxRoomService.free(ultraLuxRoom1);

        System.out.println("Попробуем доставить еду в забронированный и не забронированный номер");
        ultraLuxRoomService.reserve(ultraLuxRoom1);
        ultraLuxRoomService.foodDelivery(ultraLuxRoom1);
        ultraLuxRoomService.foodDelivery(ultraLuxRoom2);

        //При попытке доставить еду в номер ниже Lux у нас возникает ошибка (можно это проверить раскоментив код)
        //ultraLuxRoomService.foodDelivery(economyRoom);
    }
}
