package defpackage;

import org.telegram.ui.Wallet.WalletEngine2;
public final class x2d implements Runnable {
    public final byte a;
    public final WalletEngine2 b;
    public final vmc c;

    public x2d(WalletEngine2 walletEngine2, vmc vmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(vmcVar);
                return;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(vmcVar);
                return;
            default:
                walletEngine2.lambda$balance$17(vmcVar);
                return;
        }
    }
}
