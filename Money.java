class Money {
  final int value;
  
  Money(int value){
    this.value = value;
  }

  public Money add (Money purse){
    return new Money(this.value + purse.value);
  }

  public Money minus (Money purse){
    return new Money(this.value - purse.value);
  }

}