package defpackage;

import java.util.List;
public final class x1d implements k94 {
    public m94 a;
    public c7c b;
    public byte c;
    public long d;
    public v1d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.l94 r26, defpackage.h21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x1d.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        return bod.a((ic3) l94Var);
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
        v1d v1dVar = this.e;
        if (v1dVar != null) {
            v1dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.a = m94Var;
        this.b = m94Var.c0(0, 1);
        m94Var.B();
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
