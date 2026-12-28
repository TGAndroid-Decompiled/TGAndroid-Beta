package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class yd7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final nwc c;

    public yd7(gj7 gj7Var, nwc nwcVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = nwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nwc nwcVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yd7(gj7Var, nwcVar, (byte) 1));
                return;
            default:
                long G1 = xa7.G1(nwcVar.peer_id);
                boolean z = nwcVar.blocked;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                if (z) {
                    if (longSparseIntArray.indexOfKey(G1) < 0) {
                        longSparseIntArray.put(G1, 1);
                    }
                } else {
                    longSparseIntArray.delete(G1);
                }
                gj7Var.getNotificationCenter().k(46, new Object[0]);
                gj7Var.S1().m0(G1, nwcVar.blocked_my_stories_from, false);
                return;
        }
    }
}
