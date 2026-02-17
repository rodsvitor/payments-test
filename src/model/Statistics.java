package src.model;

import java.math.BigDecimal;
import java.util.Map;

public class Statistics {

  private int totalPayments;
  private BigDecimal totalAmount;
  private BigDecimal averageAmount;
  private Map<Status, Long> countByStatus;
  private Map<Status, BigDecimal> amountByStatus;


  @Override
  public String toString() {
    return "Statistics [totalPayments=" + totalPayments + ",\ntotalAmount=" + totalAmount + ",\naverageAmount="
        + averageAmount + ",\ncountByStatus=" + countByStatus + ",\namountByStatus=" + amountByStatus + "]";
  }


  public int getTotalPayments() {
    return totalPayments;
  }


  public void setTotalPayments(int totalPayments) {
    this.totalPayments = totalPayments;
  }


  public BigDecimal getTotalAmount() {
    return totalAmount;
  }


  public void setTotalAmount(BigDecimal totalAmount) {
    this.totalAmount = totalAmount;
  }


  public BigDecimal getAverageAmount() {
    return averageAmount;
  }


  public void setAverageAmount(BigDecimal averageAmount) {
    this.averageAmount = averageAmount;
  }

  public Map<Status, Long> getCountByStatus() {
    return countByStatus;
  }


  public void setCountByStatus(Map<Status, Long> countByStatus) {
    this.countByStatus = countByStatus;
  }


  public Map<Status, BigDecimal> getAmountByStatus() {
    return amountByStatus;
  }


  public void setAmountByStatus(Map<Status, BigDecimal> amountByStatus) {
    this.amountByStatus = amountByStatus;
  }  

  
  
  
}
