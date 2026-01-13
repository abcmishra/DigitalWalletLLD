import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

public class DigitalWalletApplication {

    public static void main(String[] args) {

        // Repositories
        WalletRepository walletRepo = new InMemoryWalletRepository();
        TransactionRepository transactionRepo = new InMemoryTransactionRepository();

        // Services
        TransactionService transactionService = new TransactionService(transactionRepo);
        WalletService walletService = new WalletService(walletRepo, transactionService);
        LockManager lockManager = new LockManager();
        TransferService transferService = new TransferService(
                walletRepo,
                transactionService,
                lockManager
        );

        // Create wallets
        Wallet aliceWallet = walletService.createWallet("user_alice", Currency.getInstance("INR"));
        Wallet bobWallet = walletService.createWallet("user_bob", Currency.getInstance("INR"));

        System.out.println("Wallets created:");
        System.out.println("Alice Wallet ID: " + aliceWallet.getWalletId());
        System.out.println("Bob Wallet ID: " + bobWallet.getWalletId());

        // Add balance
        walletService.addBalance(aliceWallet.getWalletId(), new BigDecimal("1000"));
        System.out.println("\nAlice balance after credit: " +
                walletRepo.findById(aliceWallet.getWalletId()).getBalance());

        // Transfer money
        transferService.transfer(
                aliceWallet.getWalletId(),
                bobWallet.getWalletId(),
                new BigDecimal("250")
        );

        // Print balances
        System.out.println("\nBalances after transfer:");
        System.out.println("Alice Balance: " +
                walletRepo.findById(aliceWallet.getWalletId()).getBalance());
        System.out.println("Bob Balance: " +
                walletRepo.findById(bobWallet.getWalletId()).getBalance());

        // Transaction history
        System.out.println("\nAlice Transaction History:");
        List<Transaction> aliceTxns =
                transactionRepo.findByWalletId(aliceWallet.getWalletId());
        aliceTxns.forEach(System.out::println);

        System.out.println("\nBob Transaction History:");
        List<Transaction> bobTxns =
                transactionRepo.findByWalletId(bobWallet.getWalletId());
        bobTxns.forEach(System.out::println);
    }
}
