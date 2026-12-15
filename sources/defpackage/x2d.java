package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class x2d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final qmc c;

    public x2d(AtomicBoolean atomicBoolean, qmc qmcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, qmcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, qmcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, qmcVar);
                return;
        }
    }
}
