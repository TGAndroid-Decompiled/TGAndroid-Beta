package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class zc6 implements Runnable {
    public final byte a;
    public final ba8 b;

    public zc6(ba8 ba8Var, byte b) {
        this.a = b;
        this.b = ba8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ba8 ba8Var = this.b;
        switch (b) {
            case 0:
                ba8Var.a();
                return;
            case 1:
                if (ba8Var.P != null && !ba8Var.V) {
                    ol.r(ba8Var.W);
                    ba8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = ba8Var.P;
                    ConnectionsManager.getInstance(ba8Var.O).sendRequestTyped(getgroupcallstars, new pc((byte) 0), new gg2(ba8Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                ol.r(ba8Var.e0);
                t31 t31Var = ba8Var.a0;
                if (t31Var != null) {
                    t31Var.b();
                    ba8Var.a0 = null;
                }
                long j = ba8Var.S;
                if (j > 0) {
                    ba8Var.S = 0L;
                    ba8Var.T = true;
                    ba8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                ba8Var.i();
                return;
            default:
                ba8Var.e.O(true);
                ba8Var.n.O(true);
                return;
        }
    }
}
