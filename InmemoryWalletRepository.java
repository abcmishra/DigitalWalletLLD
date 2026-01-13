import java.util.concurrent.ConcurrentHashMap;

class InMemoryWalletRepository implements WalletRepository {

    private final ConcurrentHashMap<String, Wallet> store = new ConcurrentHashMap<>();

    @Override
    public Wallet findById(String walletId) {
        Wallet wallet = store.get(walletId);
        if (wallet == null) throw new WalletNotFoundException();
        return wallet;
    }

    @Override
    public Wallet findByUserId(String userId) {
        return store.values()
                .stream()
                .filter(w -> w.getUserId().equals(userId))
                .findFirst()
                .orElseThrow(WalletNotFoundException::new);
    }

    @Override
    public void save(Wallet wallet) {
        store.put(wallet.getWalletId(), wallet);
    }
}

