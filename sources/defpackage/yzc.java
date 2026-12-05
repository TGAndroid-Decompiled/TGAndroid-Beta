package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class yzc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final a95 d;
    public final String e;
    public final yjc f;

    public yzc(WalletEngine2 walletEngine2, byte[] bArr, a95 a95Var, String str, yjc yjcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = a95Var;
        this.e = str;
        this.f = yjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.f;
        String str = this.e;
        a95 a95Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, a95Var, str, yjcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, a95Var, str, yjcVar);
                return;
        }
    }
}
