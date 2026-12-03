package defpackage;

import java.util.function.IntSupplier;
public final class xt2 extends qt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final yt2 v(eu2 eu2Var) {
        boolean z;
        xv9 xv9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            xv9Var = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            xv9Var = new xv9(this.d);
        }
        yt2 yt2Var = new yt2(s(), xv9Var, this.f, this.g, this.h, this.a);
        q(eu2Var, yt2Var);
        return yt2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i <= i2) {
            this.f = i;
            this.g = i2;
            return;
        }
        nf6.i(z00.h(i, i2, "range ", ".."));
    }
}
