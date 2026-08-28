class Bank {
  private boolean[] available;

  public Bank(boolean[] available) {
    this.available = available;
  }

  public void mod_available(int count_Id, boolean b) {
    available[count_Id] = b;
  }

  public boolean available(int avail) {
    return this.available[avail];
  }

  public int length() {
    return this.available.length;
  }
}
