class WalletService {

    private final WalletRepository walletRepo;
    private final TransactionService transactionService;

    public Wallet createWallet(String userId, Currency currency) {
        Wallet wallet = new Wallet(UUID.randomUUID().toString(), userId, BigDecimal.ZERO, currency, WalletStatus.ACTIVE);
        walletRepo.save(wallet);
        return wallet;
    }

    public void addBalance(String walletId, BigDecimal amount) {
        Wallet wallet = walletRepo.findById(walletId);
        wallet.credit(amount);
        walletRepo.save(wallet);

        transactionService.logCredit(walletId, amount);
    }

    public void deductBalance(String walletId, BigDecimal amount) {
        Wallet wallet = walletRepo.findById(walletId);
        wallet.debit(amount);
        walletRepo.save(wallet);

        transactionService.logDebit(walletId, amount);
    }
}
