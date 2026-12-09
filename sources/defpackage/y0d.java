package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class y0d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final la5 d;
    public final String e;
    public final zkc f;

    public y0d(WalletEngine2 walletEngine2, byte[] bArr, la5 la5Var, String str, zkc zkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = la5Var;
        this.e = str;
        this.f = zkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.f;
        String str = this.e;
        la5 la5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, la5Var, str, zkcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, la5Var, str, zkcVar);
                return;
        }
    }
}
