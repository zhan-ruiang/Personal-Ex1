public class Arrival extends BankEvent1 {
  public Arrival(Customer cus, Bank bank, double time) {
    super(cus, bank, time);
  }

  @Override
  public String toString() {
    String str = String.format(": Customer %d arrives", this.cus_Id());
    return super.toString() + str;
  }

  @Override
  public Event[] simulate() {
    int counter = -1;
    for (int i = 0; i < this.getBank().length(); i += 1) {
      if (this.getBank().available(i) == true) {
        counter = i;
        break;
      }
    }
    if (counter == -1) {
      // If no such counter can be found, the customer
      // should depart.
      return new Event[] {new Depature(this.getCus(), this.getBank(), this.getTime())};
    } else {
      this.getCus().allocate_counter(counter);
      // Else, the customer should go the the first
      // available counter and get served.
      return new Event[] {new Service_begin(this.getCus(), this.getBank(), this.getTime())};
    }
  }
}
