public class FlashSaleApp {
    public static void main(String[] args) {
        TicketInventory ticketInventory = new TicketInventory(10);
        for (int i = 1;i <= 50;i += 1) {
            String s = "Buyer : "+i;
            ticketInventory.bookTicket(s);
        }
        System.out.println("Available Ticket : "+ticketInventory.getAvailableTickets());
        System.out.println("Booked Tickets : "+ticketInventory.getTotalBooked());
    }
}
