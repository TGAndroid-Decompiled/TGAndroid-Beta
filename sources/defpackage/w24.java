package defpackage;

import java.util.LinkedHashSet;
public final class w24 implements Runnable {
    public final x24 a;

    public w24(x24 x24Var) {
        this.a = x24Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        i14 i14Var = new i14(this, str, (byte) 4);
        if (zw3.d(str)) {
            t7b.G3.c(bgc.t0, str, new gy1(linkedHashSet, i14Var, (byte) 17));
        } else {
            i14Var.run();
        }
    }
}
