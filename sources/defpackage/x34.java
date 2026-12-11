package defpackage;

import java.util.LinkedHashSet;
public final class x34 implements Runnable {
    public final y34 a;

    public x34(y34 y34Var) {
        this.a = y34Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        g04 g04Var = new g04(this, str, (byte) 5);
        if (ay3.d(str)) {
            abb.H3.c(djc.t0, str, new tx1(linkedHashSet, g04Var, (byte) 18));
        } else {
            g04Var.run();
        }
    }
}
