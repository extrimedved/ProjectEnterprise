public class LuxRoomServiceRealization<T extends LuxRoom> implements LuxRoomService<T> {
    @Override
    public void clean(T room) {
        System.out.println("Убираем спальню: " + room.getNumberRoom());
    }

    @Override
    public void reserve(T room) {
        if(room.getReservation()){
            throw new RoomReservedException(
                "Комната " + room.getNumberRoom() + " уже зарезервирована!"
            );
        }
        room.updateReservation(true);
        System.out.println("Спальня зарезервирована: " + room.getNumberRoom());
    }

    @Override
    public void free(T room) {
        if(!room.getReservation()){
            System.out.println("Спальня " + room.getNumberRoom() + " никем не зарезервирована");
            return;
        }
        room.updateReservation(false);
        System.out.println("Спальня освобождена: " + room.getNumberRoom());
    }
    @Override
    public void foodDelivery(T room) {
        if (!room.getReservation()) {
            System.out.println("Нельзя доставить еду т.к. люкс комната " + room.getNumberRoom() + " не зарезервирован");
            return;
        }
        System.out.println("Еда доставлена в люкс комнату " + room.getNumberRoom());
    }
}
