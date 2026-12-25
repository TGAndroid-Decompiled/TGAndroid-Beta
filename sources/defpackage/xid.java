package defpackage;

import java.util.List;
public final class xid implements rf4 {
    public tf4 a;
    public llc b;
    public byte c;
    public long d;
    public vid e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.sf4 r23, defpackage.u41 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xid.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        return b5e.a((vg3) sf4Var);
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
        vid vidVar = this.e;
        if (vidVar != null) {
            vidVar.b(j2);
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.a = tf4Var;
        this.b = tf4Var.m1(0, 1);
        tf4Var.Z();
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
