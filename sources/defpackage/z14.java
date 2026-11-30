package defpackage;

import java.util.LinkedHashSet;
public final class z14 implements Runnable {
    public final a24 a;

    public z14(a24 a24Var) {
        this.a = a24Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        hy3 hy3Var = new hy3(this, str, (byte) 5);
        if (bw3.d(str)) {
            o6b.G3.c(wec.t0, str, new ux1(linkedHashSet, hy3Var, (byte) 17));
        } else {
            hy3Var.run();
        }
    }
}
