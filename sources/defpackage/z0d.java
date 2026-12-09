package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class z0d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final zkc c;

    public z0d(WalletEngine2 walletEngine2, zkc zkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = zkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(zkcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(zkcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(zkcVar);
                return;
        }
    }
}
