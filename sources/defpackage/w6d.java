package defpackage;

import java.util.List;
public final class w6d implements za4 {
    public bb4 a;
    public wbc b;
    public byte c;
    public long d;
    public u6d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.ab4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w6d.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        return ysd.a((yd3) ab4Var);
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
        u6d u6dVar = this.e;
        if (u6dVar != null) {
            u6dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
        this.b = bb4Var.m0(0, 1);
        bb4Var.C();
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
