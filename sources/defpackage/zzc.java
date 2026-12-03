package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class zzc implements pic {
    public final byte a;
    public final j0d b;

    public zzc(j0d j0dVar, byte b) {
        this.a = b;
        this.b = j0dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j0d j0dVar = this.b;
        switch (b) {
            case 0:
                j0dVar.r0((String) obj);
                return;
            case 1:
                j0dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                j0dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                j0dVar.r0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}
