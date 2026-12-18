package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class wed implements yvc {
    public final byte a;
    public final ffd b;

    public wed(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                ffdVar.y0((String) obj);
                return;
            case 1:
                ffdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                ffdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                ffdVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}
