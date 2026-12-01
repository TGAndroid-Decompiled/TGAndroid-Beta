package defpackage;

import java.util.List;
public final class w1d implements l94 {
    public n94 a;
    public a7c b;
    public byte c;
    public long d;
    public u1d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.m94 r26, defpackage.h21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1d.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        return aod.a((ic3) m94Var);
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
        u1d u1dVar = this.e;
        if (u1dVar != null) {
            u1dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.a = n94Var;
        this.b = n94Var.c0(0, 1);
        n94Var.B();
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
