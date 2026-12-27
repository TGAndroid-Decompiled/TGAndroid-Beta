package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class yye implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final vg5 d;
    public final String e;
    public final jhe f;

    public yye(WalletEngine2 walletEngine2, byte[] bArr, vg5 vg5Var, String str, jhe jheVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = vg5Var;
        this.e = str;
        this.f = jheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.f;
        String str = this.e;
        vg5 vg5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, vg5Var, str, jheVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, vg5Var, str, jheVar);
                return;
        }
    }
}
