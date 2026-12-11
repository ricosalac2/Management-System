public class Payment {
    private int paymentId;
    private int saleId;
    private String paymentMethod;
    private double amountPaid;
    private double changeAmount;

    public Payment(int saleId, String paymentMethod, double amountPaid, double totalAmount) {
        this.saleId = saleId;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        
        this.changeAmount = amountPaid - totalAmount;
    }

   
    public boolean isPaymentValid(double totalAmount) {
        if (amountPaid < totalAmount) {
            System.out.println("Kulang ang bayad ni customer!");
            return false;
        }
        return true;
    }

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public double getChangeAmount() { return changeAmount; }
    public void setChangeAmount(double changeAmount) { this.changeAmount = changeAmount; }
}