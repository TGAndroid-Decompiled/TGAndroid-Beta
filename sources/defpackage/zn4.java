package defpackage;

import java.util.List;
public final class zn4 implements za4 {
    public bb4 f;
    public wbc g;
    public hm7 i;
    public bo4 j;
    public int k;
    public int l;
    public yn4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final p68 b = new p68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.ab4 r32, defpackage.e31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn4.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        yd3 yd3Var = (yd3) ab4Var;
        qwe.a(yd3Var, false, false);
        p68 p68Var = new p68(4);
        yd3Var.f(p68Var.a, 0, 4, false);
        if (p68Var.C() != 1716281667) {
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
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        this.g = bb4Var.m0(0, 1);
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
