import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TicketInventory {
    private int availableTickets;
    private ArrayList<String> BuyersName = new ArrayList<>();
    public TicketInventory(int totalTickets) {
        this.availableTickets = totalTickets;
    }
    public boolean bookTicket(String buyername) {
        if (availableTickets <= 0) return false;
        try {
            Thread.sleep(10);
        }
        catch (InterruptedException e) {
            System.out.println("Interrupted");
            return false;
        }
        availableTickets -= 1;
        BuyersName.add(buyername);
        return true;
    }
    public int getAvailableTickets() {
        return availableTickets;
    }
    public int getTotalBooked() {
        return BuyersName.size();
    }
}