package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class yuc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final zec c;

    public yuc(WalletEngine2 walletEngine2, zec zecVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = zecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zec zecVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(zecVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(zecVar);
                return;
            default:
                walletEngine2.lambda$balance$17(zecVar);
                return;
        }
    }
}
