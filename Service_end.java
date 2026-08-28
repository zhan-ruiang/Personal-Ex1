public class Service_end extends BankEvent1 {
  public Service_end(Customer cus, Bank bank, double time) {
    super(cus, bank, time);
  }

  @Override
  public String toString() {
    String str =
        String.format(
            ": Customer %d service ends (at Counter %d)",
            this.cus_Id(), this.getCus().get_counter());
    return super.toString() + str;
  }

  @Override
  public Event[] simulate() {
    // The current event is a service-end event.
    // Mark the counter is available, then schedule
    // a departure event at the current time.
    this.getBank().mod_available(this.getCus().get_counter(), true);
    return new Event[] {new Depature(this.getCus(), this.getBank(), this.getTime())};
  }
}
