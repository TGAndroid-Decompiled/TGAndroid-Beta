package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class x2d implements Runnable {
    public final byte a = 0;
    public final WalletEngine2 b;
    public final zmc c;
    public final String d;

    public x2d(WalletEngine2 walletEngine2, zmc zmcVar, String str) {
        this.b = walletEngine2;
        this.c = zmcVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        zmc zmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, zmcVar);
                return;
            default:
                walletEngine2.lambda$previewSignMessage$10(zmcVar, str);
                return;
        }
    }

    public x2d(WalletEngine2 walletEngine2, String str, zmc zmcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = zmcVar;
    }
}
