package defpackage;

import java.util.List;
public final class zn4 implements za4 {
    public bb4 f;
    public wec g;
    public pn7 i;
    public bo4 j;
    public int k;
    public int l;
    public yn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final m88 b = new m88(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final b31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.ab4 r32, defpackage.b31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn4.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        sd3 sd3Var = (sd3) ab4Var;
        e0f.a(sd3Var, false, false);
        m88 m88Var = new m88(4);
        sd3Var.d(m88Var.a, 0, 4, false);
        if (m88Var.C() != 1716281667) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            yn4 yn4Var = this.m;
            if (yn4Var != null) {
                yn4Var.d(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.o = j3;
        this.n = 0;
        this.b.K(0);
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        this.g = bb4Var.r0(0, 1);
        bb4Var.j0();
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
