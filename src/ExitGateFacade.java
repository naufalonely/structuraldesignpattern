public class ExitGateFacade {

    private TariffService tariffService = new TariffService();
    private PaymentService paymentService = new PaymentService();
    private SlotService slotService = new SlotService();
    private TransactionService transactionService = new TransactionService();

    public void processExit(String vehicleId) {
        int fee = tariffService.calculateFee(vehicleId);
        paymentService.processPayment(fee);
        slotService.updateSlotStatus();
        transactionService.recordTransaction();
        System.out.println("Kendaraan boleh keluar");
    }
}