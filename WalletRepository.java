public class WalletRepository {
    Wallet findById(String walletId);
    Wallet findByUserId(String userId);
    void save(Wallet wallet);

}
