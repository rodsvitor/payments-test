package src.service;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static src.model.Status.SUCCESS;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import src.model.*;

public class PaymentProcessor {

  // @Autowired
  // private PaymentRepository paymentRepository;

  private final Collection<Payment> payments = Collections.synchronizedCollection(new ArrayList<>());

  private final AtomicInteger idGenerator = new AtomicInteger(0);

  public Payment addNewPayment(Payment paymentRequest) { 
    // TODO some validations

    paymentRequest.setId(idGenerator.incrementAndGet());
    
    payments.add(paymentRequest);
    
    return paymentRequest;

    // todo to PaymentResponse
    //return PaymentResponse;
  }

  public List<Payment> addNewPayments(List<Payment> newPayments) {
    // TODO some validations

    newPayments
        .parallelStream()
        .forEach(payment -> {

          try {

            payment.setId(idGenerator.incrementAndGet());
            Thread.sleep(50);

          } catch (InterruptedException e) {
            System.out.println("Some thread error: " + e.getMessage());
          }

          payments.add(payment);
        });

    // todo to PaymentResponse
    return newPayments;
  }

  public Collection<Payment> listAll() {
    return payments;
  }
  
  public List<Payment> listByStatus(Status status) {
    return payments
      .stream()
      .filter(e -> e.getStatus() == status)
      .toList();// unmodifiable
  }


  public Statistics calculateStatistics() {

    Statistics statistics = new Statistics();
    statistics.setTotalPayments(listAll().size());
    statistics.setTotalAmount(getTotalAmount());
    statistics.setAverageAmount(getAverage());
    statistics.setCountByStatus(getCountingByStatus());
    statistics.setAmountByStatus(getAmountByStatus());

    return statistics;

  }

  private Map<Status, BigDecimal> getAmountByStatus() {
    return payments
        .stream()
        .collect(
            groupingBy(
                Payment::getStatus,
                mapping(Payment::getAmount, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
            )
        );
  }

  private Map<Status, Long> getCountingByStatus() {
    return payments
        .stream()
        .collect(
            groupingBy(
                Payment::getStatus,
                Collectors.counting()
            )
        );
  }

  private BigDecimal getTotalAmount() {
    return listAll()
            .stream()
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  public int getNumberOfPayments() {
    return listAll().size();
  }
  
  public long getSuccessfulPayments() {
    return payments.stream()
        .filter(e -> e.getStatus().equals(SUCCESS))
        .count();
  }

  public BigDecimal getAverage() {

    if (payments.isEmpty()) {
      return BigDecimal.ZERO;
    }

    BigDecimal size = new BigDecimal(payments.size());

    BigDecimal sum = payments
      .stream()
      .map(Payment::getAmount)
      .reduce(BigDecimal.ZERO, BigDecimal::add)
      ;

    return sum.divide(size, RoundingMode.HALF_UP);
  }
  
}
