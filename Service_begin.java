public class Service_begin extends BankEvent1 {
  private double serviceTime;
  private int count_Id;

  public Service_begin(Customer cus, Bank bank, double time) {
    super(cus, bank, time);
    this.serviceTime = this.getCus().serviceTime();
  }

  @Override
  public String toString() {
    String str =
        String.format(
            ": Customer %d service begins (at Counter %d)",
            this.cus_Id(), this.getCus().get_counter());
    return super.toString() + str;
  }

  @Override
  public Event[] simulate() {
    {
      this.getBank().mod_available(this.getCus().get_counter(), false);

      double endTime = this.getTime() + this.serviceTime;
      return new Event[] {new Service_end(this.getCus(), this.getBank(), endTime)};
    }
  }
}
