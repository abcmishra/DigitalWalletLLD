class TransactionService {

    private final TransactionRepository transactionRepo;

    public void logCredit(String walletId, BigDecimal amount) {
        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                null,
                walletId,
                amount,
                TransactionType.CREDIT,
                TransactionStatus.SUCCESS,
                Instant.now()
        );
        transactionRepo.save(txn);
    }

    public void logDebit(String walletId, BigDecimal amount) {
        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                walletId,
                null,
                amount,
                TransactionType.DEBIT,
                TransactionStatus.SUCCESS,
                Instant.now()
        );
        transactionRepo.save(txn);
    }

    public void logTransfer(String fromWalletId, String toWalletId, BigDecimal amount) {
        Transaction txn = new Transaction(
                UUID.randomUUID().toString(),
                fromWalletId,
                toWalletId,
                amount,
                TransactionType.TRANSFER,
                TransactionStatus.SUCCESS,
                Instant.now()
        );
        transactionRepo.save(txn);
    }
}

