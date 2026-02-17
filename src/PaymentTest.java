package src;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

import src.model.Payment;
import src.model.Status;
import src.service.PaymentProcessor;

import static java.util.Comparator.comparing;

class PaymentTest {

  void main() { // JAVA 25

    // PENDING, SUCCESS, FAILED;
    PaymentProcessor paymentProcessor = new PaymentProcessor();

    insertSomePayments(paymentProcessor);

    // should print all the payments saved
    printList("All payments", paymentProcessor.listAll());

    // should print just 3 payments with status sucess
    printList("Payments with specific status", paymentProcessor.listByStatus(Status.SUCCESS));

    // Should print statistics
    System.out.println("\n" + paymentProcessor.calculateStatistics());

    // Should sort payments by amount
    List<Payment> sortedLIst = paymentProcessor.listAll()
            .stream()
            .sorted(comparing(Payment::getAmount))
            .toList();

    printList("Sort payments by amount", sortedLIst);

    // Play with threads
    var listForThreads = List.of(
      new Payment(new BigDecimal(37), "USD", Status.PENDING),
      new Payment(new BigDecimal(45), "USD", Status.SUCCESS),
      new Payment(new BigDecimal(72), "USD", Status.FAILED),
      new Payment(new BigDecimal(37), "USD", Status.PENDING),
      new Payment(new BigDecimal(45), "USD", Status.SUCCESS),
      new Payment(new BigDecimal(72), "USD", Status.FAILED),
      new Payment(new BigDecimal(37), "USD", Status.PENDING),
      new Payment(new BigDecimal(45), "USD", Status.SUCCESS),
      new Payment(new BigDecimal(72), "USD", Status.FAILED),
      new Payment(new BigDecimal(37), "USD", Status.PENDING),
      new Payment(new BigDecimal(45), "USD", Status.SUCCESS),
      new Payment(new BigDecimal(72), "USD", Status.FAILED));

    List<Payment> processedList = paymentProcessor.addNewPayments(listForThreads);

    printList("Processed Thread-List", processedList);

  }

  private static void insertSomePayments(PaymentProcessor paymentProcessor) {

    Payment payment1 = new Payment(new BigDecimal(100), "USD", Status.PENDING);
    Payment payment2 = new Payment(new BigDecimal(120), "USD", Status.PENDING);
    Payment payment3 = new Payment(new BigDecimal(240), "USD", Status.PENDING);

    Payment payment4 = new Payment(new BigDecimal(300), "USD", Status.SUCCESS);
    Payment payment5 = new Payment(new BigDecimal(400), "USD", Status.SUCCESS);
    Payment payment6 = new Payment(new BigDecimal(500), "USD", Status.SUCCESS);

    Payment payment7 = new Payment(new BigDecimal(50), "USD", Status.FAILED);
    Payment payment8 = new Payment(new BigDecimal(70), "USD", Status.FAILED);
    Payment payment9 = new Payment(new BigDecimal(90), "USD", Status.FAILED);

    paymentProcessor.addNewPayment(payment1);
    paymentProcessor.addNewPayment(payment2);
    paymentProcessor.addNewPayment(payment3);
    paymentProcessor.addNewPayment(payment4);
    paymentProcessor.addNewPayment(payment5);
    paymentProcessor.addNewPayment(payment6);
    paymentProcessor.addNewPayment(payment7);
    paymentProcessor.addNewPayment(payment8);
    paymentProcessor.addNewPayment(payment9);

  }

  void printList(String message, Collection<Payment> list) {
    System.out.println("\n" + message + ":");
    list.forEach(System.out::println);
  }
}