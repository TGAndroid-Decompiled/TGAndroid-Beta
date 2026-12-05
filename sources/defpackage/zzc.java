package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class zzc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final yjc c;

    public zzc(WalletEngine2 walletEngine2, yjc yjcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = yjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(yjcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(yjcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(yjcVar);
                return;
        }
    }
}
