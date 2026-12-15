package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class z2d implements Runnable {
    public final byte a;
    public final AtomicBoolean b;
    public final smc c;

    public z2d(AtomicBoolean atomicBoolean, smc smcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = smcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        smc smcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, smcVar);
                return;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, smcVar);
                return;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, smcVar);
                return;
        }
    }
}
