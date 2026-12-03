package defpackage;

import java.util.List;
public final class w2d implements fa4 {
    public ha4 a;
    public v7c b;
    public byte c;
    public long d;
    public u2d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.ga4 r26, defpackage.u21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w2d.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        return apd.a((cd3) ga4Var);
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
        u2d u2dVar = this.e;
        if (u2dVar != null) {
            u2dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.a = ha4Var;
        this.b = ha4Var.e0(0, 1);
        ha4Var.B();
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
