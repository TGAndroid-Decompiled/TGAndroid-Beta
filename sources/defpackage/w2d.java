package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class w2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final byte[] c;
    public final hb5 d;
    public final String e;
    public final vmc f;

    public w2d(WalletEngine2 walletEngine2, byte[] bArr, hb5 hb5Var, String str, vmc vmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = hb5Var;
        this.e = str;
        this.f = vmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.f;
        String str = this.e;
        hb5 hb5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, hb5Var, str, vmcVar);
                return;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, hb5Var, str, vmcVar);
                return;
        }
    }
}
