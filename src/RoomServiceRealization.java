public class RoomServiceRealization<T extends Room> implements RoomService<T> {
    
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
}
