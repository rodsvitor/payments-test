package src.model;

import java.math.BigDecimal;

public class Payment {
  
  private int id;
  private BigDecimal amount;
  private String currency;
  private Status status;

  public Payment(BigDecimal amount, String currency, Status status) {
    this.amount = amount;
    this.currency = currency;
    this.status = status;
  }

  @Override
  public String toString() {
    return "Payment [id=" + id + ", amount=" + amount + ", currency=" + currency + ", status=" + status + "]";
  }


  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + id;
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    Payment other = (Payment) obj;
    if (id != other.id)
      return false;
    return true;
  }


  public int getId() {
    return id;
  }


  public void setId(int id) {
    this.id = id;
  }


  public BigDecimal getAmount() {
    return amount;
  }


  public void setAmount(BigDecimal amount) {
    this.amount = amount;
  }


  public String getCurrency() {
    return currency;
  }


  public void setCurrency(String currency) {
    this.currency = currency;
  }


  public Status getStatus() {
    return status;
  }


  public void setStatus(Status status) {
    this.status = status;
  }

  

}