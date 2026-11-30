package defpackage;

import java.util.LinkedHashSet;
public final class w14 implements Runnable {
    public final x14 a;

    public w14(x14 x14Var) {
        this.a = x14Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        ey3 ey3Var = new ey3(this, str, (byte) 5);
        if (yv3.d(str)) {
            i5b.G3.c(pdc.t0, str, new ux1(linkedHashSet, ey3Var, (byte) 17));
        } else {
            ey3Var.run();
        }
    }
}
