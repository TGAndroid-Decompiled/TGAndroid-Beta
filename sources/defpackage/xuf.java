package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class xuf implements ubf {
    public final byte a;
    public final gvf b;

    public xuf(gvf gvfVar, byte b) {
        this.a = b;
        this.b = gvfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gvf gvfVar = this.b;
        switch (b) {
            case 0:
                gvfVar.z0((String) obj);
                return;
            case 1:
                gvfVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            case 2:
                gvfVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
            default:
                gvfVar.u0 = (TL_wallet.walletTransaction) obj;
                return;
        }
    }
}
