package defpackage;

import java.util.List;
public final class xtf implements wb4 {
    public yb4 a;
    public axe b;
    public byte c;
    public long d;
    public vtf e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.xb4 r23, defpackage.o31 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtf.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        return agg.a((sd3) xb4Var);
    }

    @Override
    public final void d(long j, long j2) {
        byte b;
        if (j == 0) {
            b = 0;
        } else {
            b = 4;
        }
        this.c = b;
        vtf vtfVar = this.e;
        if (vtfVar != null) {
            vtfVar.b(j2);
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.a = yb4Var;
        this.b = yb4Var.X0(0, 1);
        yb4Var.n0();
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
