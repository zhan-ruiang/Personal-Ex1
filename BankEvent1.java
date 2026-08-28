public abstract class BankEvent1 extends Event {
  private int customerId;
  private double time;
  private Customer cus;
  private Bank bank;

  public BankEvent1(Customer cus, Bank bank, double time) {
    super(time);
    this.customerId = cus.get_customerId();
    this.time = time;
    this.bank = bank;
    this.cus = cus;
  }

  public double getTime() {
    return this.time;
  }

  public int cus_Id() {
    return this.customerId;
  }

  public Customer getCus() {
    return this.cus;
  }

  public Bank getBank() {
    return this.bank;
  }

  public abstract Event[] simulate();
}
