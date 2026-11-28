package shop.tantangan;

import java.util.List;
import shop.discount.NoDiscount;
import shop.exception.PaymentFailedException;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.notify.SmsChannel;
import shop.notify.WhatsAppChannel;
import shop.payment.QrisPayment;
import shop.service.CheckoutService;
import shop.service.InvoicePrinter;
import shop.service.Notifier;
import shop.service.OrderCalculator;

public class TantanganB {
    public static void main(String[] args) throws PaymentFailedException {
        Notifier multiNotifier = new Notifier(List.of(new SmsChannel(), new WhatsAppChannel()));
        CheckoutService checkout = new CheckoutService(
                new OrderCalculator(10_000),
                new InvoicePrinter(),
                multiNotifier);

        Order order = new Order("NT-01", new Address("Doni", "Bukittinggi"))
                .add(new PhysicalProduct("KOPI", "Kopi Gayo 250g", 85_000, 300), 1);

        checkout.checkout(order, new NoDiscount(), new QrisPayment());
    }
}