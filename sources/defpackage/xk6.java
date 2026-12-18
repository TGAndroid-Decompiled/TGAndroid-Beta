package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class xk6 implements Runnable {
    public final byte a;
    public final mk8 b;

    public xk6(mk8 mk8Var, byte b) {
        this.a = b;
        this.b = mk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk8 mk8Var = this.b;
        switch (b) {
            case 0:
                mk8Var.a();
                return;
            case 1:
                if (mk8Var.S != null && !mk8Var.b0) {
                    cm.r(mk8Var.c0);
                    mk8Var.b0 = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = mk8Var.S;
                    ConnectionsManager.getInstance(mk8Var.R).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new ai2(mk8Var, getgroupcallstars, (byte) 26));
                    return;
                }
                return;
            case 2:
                cm.r(mk8Var.h0);
                w41 w41Var = mk8Var.d0;
                if (w41Var != null) {
                    w41Var.b();
                    mk8Var.d0 = null;
                }
                long j = mk8Var.V;
                if (j > 0) {
                    mk8Var.V = 0L;
                    mk8Var.W = true;
                    mk8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                mk8Var.i();
                return;
            default:
                mk8Var.e.O(true);
                mk8Var.n.O(true);
                return;
        }
    }
}
