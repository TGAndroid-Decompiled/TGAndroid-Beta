package defpackage;

import java.util.function.IntSupplier;
public final class yv2 extends rv2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final zv2 v(fw2 fw2Var) {
        boolean z;
        b7a b7aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            b7aVar = intSupplier;
        } else {
            int i = this.d;
            if (i >= this.f && i <= this.g) {
                z = true;
            } else {
                z = false;
            }
            r(z, Integer.valueOf(i));
            b7aVar = new b7a(this.d);
        }
        zv2 zv2Var = new zv2(s(), b7aVar, this.f, this.g, this.h, this.a);
        q(fw2Var, zv2Var);
        return zv2Var;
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
        nn6.k(y40.h(i, i2, "range ", ".."));
    }
}
