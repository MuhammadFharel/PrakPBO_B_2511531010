package shop.demo;

import shop.model.Voucher;

/** Demo validasi Builder Voucher. */
public class VoucherDemo {
    public static void main(String[] args) {
        Voucher valid = new Voucher.Builder("KOPIHEMAT15", 15)
                .minimumPurchase(50_000)
                .description("Diskon 15% minimal belanja Rp50.000")
                .build();
        System.out.println("Voucher sah: " + valid.getCode() + " (" + valid.getPercent() + "%) - " + valid.getDescription());

        try {
            new Voucher.Builder("DISKON70", 70).build();
        } catch (IllegalStateException e) {
            System.out.println("Voucher tidak sah ditolak: " + e.getMessage());
        }
    }
}
