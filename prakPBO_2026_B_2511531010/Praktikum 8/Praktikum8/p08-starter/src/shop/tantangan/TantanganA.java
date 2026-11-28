package shop.tantangan;

import shop.discount.NoDiscount;
import shop.exception.PaymentFailedException;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.payment.QrisPayment;
import shop.service.CheckoutService;
import shop.service.InvoicePrinter;
import shop.service.Notifier;
import shop.service.OrderCalculator;
import shop.shipping.SameDayRate;

public class TantanganA {
    public static void main(String[] args) throws PaymentFailedException {
        CheckoutService checkout = new CheckoutService(
                new OrderCalculator(new SameDayRate()),
                new InvoicePrinter(),
                new Notifier());

        // Berat 4 x 900g = 3.600g -> dibulatkan 4 kg -> Rp25.000 + Rp10.000 = Rp35.000
        Order order = new Order("SD-01", new Address("Citra", "Padang"))
                .add(new PhysicalProduct("BRS", "Beras Solok 900g", 30_000, 900), 4);

        checkout.checkout(order, new NoDiscount(), new QrisPayment());
    }
}