class Depature extends BankEvent1 {
  public Depature(Customer cus, Bank bank, double time) {
    super(cus, bank, time);
  }

  @Override
  public String toString() {
    String str = "";
    {
      str = String.format(": Customer %d departs", this.cus_Id());
    }
    return super.toString() + str;
  }

  @Override
  public Event[] simulate() {
    return new Event[] {};
  }
}
