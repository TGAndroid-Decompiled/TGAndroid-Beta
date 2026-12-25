package defpackage;

import java.util.function.IntSupplier;
public final class zw2 extends sw2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ax2 v(gx2 gx2Var) {
        boolean z;
        p7a p7aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            p7aVar = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            p7aVar = new p7a(this.d);
        }
        ax2 ax2Var = new ax2(s(), p7aVar, this.f, this.g, this.h, this.a);
        q(gx2Var, ax2Var);
        return ax2Var;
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
        to6.k(y50.h(i, i2, "range ", ".."));
    }
}
