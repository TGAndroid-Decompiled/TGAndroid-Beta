package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class zye implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final jhe c;

    public zye(WalletEngine2 walletEngine2, jhe jheVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(jheVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(jheVar);
                return;
            default:
                walletEngine2.lambda$balance$17(jheVar);
                return;
        }
    }
}
