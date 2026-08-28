class Customer {
  private double serviceTime;
  private int customerId;
  private int counterId;

  public Customer(double serviceTime, int customerId) {
    this.serviceTime = serviceTime;
    this.customerId = customerId;
    this.counterId = -1;
  }

  public int get_customerId() {
    return this.customerId;
  }

  public double serviceTime() {
    return this.serviceTime;
  }

  public void allocate_counter(int counter) {
    this.counterId = counter;
  }

  public int get_counter() {
    return this.counterId;
  }
}
