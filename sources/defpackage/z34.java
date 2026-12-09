package defpackage;

import java.util.LinkedHashSet;
public final class z34 implements Runnable {
    public final a44 a;

    public z34(a44 a44Var) {
        this.a = a44Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        i04 i04Var = new i04(this, str, (byte) 5);
        if (dy3.d(str)) {
            ebb.H3.c(njc.t0, str, new xx1(linkedHashSet, i04Var, (byte) 18));
        } else {
            i04Var.run();
        }
    }
}
