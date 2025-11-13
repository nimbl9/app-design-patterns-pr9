class RoomBookingSystem {
    public void bookRoom(String name) {
        System.out.println(name + " забронировал номер.");
    }

    public void cancelBooking(String name) {
        System.out.println(name + " отменил бронирование номера.");
    }

    public void checkAvailability() {
        System.out.println("проверяем доступность номеров...");
    }
}

class RestaurantSystem {
    public void bookTable(String name) {
        System.out.println(name + " забронировал столик в ресторане.");
    }

    public void orderFood(String name, String dish) {
        System.out.println(name + " заказал блюдо: " + dish);
    }

    public void callTaxi(String name) {
        System.out.println("такси для " + name + " заказано.");
    }
}

class EventManagementSystem {
    public void bookHall(String name) {
        System.out.println(name + " заказал конференц-зал для мероприятия.");
    }

    public void orderEquipment(String name) {
        System.out.println(name + " заказал оборудование для мероприятия.");
    }
}

class CleaningService {
    public void scheduleCleaning(String room) {
        System.out.println("уборка запланирована в номере: " + room);
    }

    public void performCleaning(String room) {
        System.out.println("уборка выполнена в номере: " + room);
    }
}

class HotelFacade {
    private RoomBookingSystem roomSystem;
    private RestaurantSystem restSystem;
    private EventManagementSystem eventSystem;
    private CleaningService cleanService;

    public HotelFacade() {
        roomSystem = new RoomBookingSystem();
        restSystem = new RestaurantSystem();
        eventSystem = new EventManagementSystem();
        cleanService = new CleaningService();
    }

    public void bookRoomWithServices(String name, String dish, String room) {
        System.out.println("========================");
        System.out.println("сценарий: бронирование номера + ресторан + уборка");
        System.out.println("========================");
        roomSystem.bookRoom(name);
        restSystem.orderFood(name, dish);
        cleanService.scheduleCleaning(room);
        System.out.println("все услуги успешно оформлены.");
    }

    public void organizeEvent(String name) {
        System.out.println("========================");
        System.out.println("сценарий: организация мероприятия");
        System.out.println("========================");
        eventSystem.bookHall(name);
        eventSystem.orderEquipment(name);
        roomSystem.bookRoom(name);
        System.out.println("мероприятие и бронирование номеров завершено.");
    }

    public void bookTableWithTaxi(String name) {
        System.out.println("========================");
        System.out.println("сценарий: бронирование стола + заказ такси");
        System.out.println("========================");
        restSystem.bookTable(name);
        restSystem.callTaxi(name);
        System.out.println("все готово для приятного вечера.");
    }

    public void cancelRoomBooking(String name) {
        System.out.println("========================");
        System.out.println("отмена бронирования");
        System.out.println("========================");
        roomSystem.cancelBooking(name);
    }

    public void requestCleaning(String room) {
        System.out.println("========================");
        System.out.println("сценарий: уборка по запросу");
        System.out.println("========================");
        cleanService.performCleaning(room);
    }
}

public class cleaning {
    public static void main(String[] args) {
        HotelFacade otel = new HotelFacade();

        otel.bookRoomWithServices("Айдар", "плов", "101");
        otel.organizeEvent("Данияр");
        otel.bookTableWithTaxi("Алия");
        otel.cancelRoomBooking("Айдар");
        otel.requestCleaning("101");
    }
}