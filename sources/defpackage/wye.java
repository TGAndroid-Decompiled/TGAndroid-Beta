package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class wye implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final jhe c;
    public final lkd d;
    public final String e;

    public wye(WalletEngine2 walletEngine2, jhe jheVar, lkd lkdVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jheVar;
        this.d = lkdVar;
        this.e = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.e;
        lkd lkdVar = this.d;
        jhe jheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(jheVar, lkdVar, str);
                return;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(jheVar, lkdVar, str);
                return;
            default:
                walletEngine2.lambda$prepareSendNFT$28(jheVar, lkdVar, str);
                return;
        }
    }
}
