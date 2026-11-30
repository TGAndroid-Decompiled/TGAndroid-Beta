package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class xuc implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final w55 d;
    public final String e;
    public final zec f;

    public xuc(WalletEngine2 walletEngine2, byte[] bArr, w55 w55Var, String str, zec zecVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = w55Var;
        this.e = str;
        this.f = zecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zec zecVar = this.f;
        String str = this.e;
        w55 w55Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, w55Var, str, zecVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, w55Var, str, zecVar);
                return;
        }
    }
}
