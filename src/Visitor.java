public class Visitor extends Person {
    private String ticketId;
    private boolean hasFastPass;

    public Visitor() {}

    public Visitor(String name, int age, String phone, String ticketId, boolean hasFastPass) {
        super(name, age, phone);
        this.ticketId = ticketId;
        this.hasFastPass = hasFastPass;
    }

    // getters and setters
    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public boolean hasFastPass() { return hasFastPass; }
    public void setHasFastPass(boolean hasFastPass) { this.hasFastPass = hasFastPass; }

    @Override
    public String toString() {
        return super.toString() + "," + ticketId + "," + hasFastPass;
    }
}