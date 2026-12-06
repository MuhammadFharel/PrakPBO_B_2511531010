package shop.model;

/** Voucher diskon yang dibuat menggunakan Builder. */
public class Voucher {
    private final String code;
    private final int percent;
    private final long minimumPurchase;
    private final String description;

    private Voucher(Builder builder) {
        this.code = builder.code;
        this.percent = builder.percent;
        this.minimumPurchase = builder.minimumPurchase;
        this.description = builder.description;
    }

    public String getCode() {
        return code;
    }

    public int getPercent() {
        return percent;
    }

    public long getMinimumPurchase() {
        return minimumPurchase;
    }

    public String getDescription() {
        return description;
    }

    public static class Builder {
        private final String code;
        private final int percent;
        private long minimumPurchase = 0;
        private String description = "";

        public Builder(String code, int percent) {
            this.code = code;
            this.percent = percent;
        }

        public Builder minimumPurchase(long minimumPurchase) {
            this.minimumPurchase = minimumPurchase;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Voucher build() {
            if (code == null || code.trim().isEmpty()) {
                throw new IllegalStateException("Kode voucher wajib diisi");
            }
            if (percent < 1 || percent > 50) {
                throw new IllegalStateException("Persentase diskon harus antara 1% sampai 50%");
            }
            return new Voucher(this);
        }
    }
}
