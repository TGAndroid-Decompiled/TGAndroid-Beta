package defpackage;

import java.util.LinkedHashSet;
public final class y24 implements Runnable {
    public final z24 a;

    public y24(z24 z24Var) {
        this.a = z24Var;
    }

    @Override
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        ly3 ly3Var = new ly3(this, str, (byte) 6);
        if (wx3.d(str)) {
            l5b.J3.c(zhf.w0, str, new mw1(linkedHashSet, ly3Var, (byte) 19));
        } else {
            ly3Var.run();
        }
    }
}
