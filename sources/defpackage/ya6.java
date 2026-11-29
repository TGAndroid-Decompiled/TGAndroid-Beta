package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ya6 implements Runnable {
    public final byte a;
    public final k78 b;

    public ya6(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.a();
                return;
            case 1:
                if (k78Var.P != null && !k78Var.V) {
                    hm.r(k78Var.W);
                    k78Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = k78Var.P;
                    ConnectionsManager.getInstance(k78Var.O).sendRequestTyped(getgroupcallstars, new lc((byte) 0), new wf2(k78Var, getgroupcallstars, (byte) 29));
                    return;
                }
                return;
            case 2:
                hm.r(k78Var.e0);
                v31 v31Var = k78Var.a0;
                if (v31Var != null) {
                    v31Var.b();
                    k78Var.a0 = null;
                }
                long j = k78Var.S;
                if (j > 0) {
                    k78Var.S = 0L;
                    k78Var.T = true;
                    k78Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                k78Var.i();
                return;
            default:
                k78Var.e.O(true);
                k78Var.n.O(true);
                return;
        }
    }
}
