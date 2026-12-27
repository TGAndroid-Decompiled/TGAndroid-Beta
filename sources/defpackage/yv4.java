package defpackage;

import java.util.List;
public final class yv4 implements mf4 {
    public final te8 a = new te8(4);
    public final te8 b = new te8(9);
    public final te8 c = new te8(11);
    public final te8 d = new te8();
    public final jca e;
    public of4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public r60 o;
    public sme p;

    public yv4() {
        ?? x63Var = new x63(new fv3());
        x63Var.b = -9223372036854775807L;
        x63Var.c = new long[0];
        x63Var.d = new long[0];
        this.e = x63Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.nf4 r34, defpackage.q41 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv4.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        te8 te8Var = this.a;
        pg3 pg3Var = (pg3) nf4Var;
        pg3Var.e(te8Var.a, 0, 3, false);
        te8Var.N(0);
        if (te8Var.D() == 4607062) {
            pg3Var.e(te8Var.a, 0, 2, false);
            te8Var.N(0);
            if ((te8Var.H() & 250) == 0) {
                pg3Var.e(te8Var.a, 0, 4, false);
                te8Var.N(0);
                int m = te8Var.m();
                pg3Var.f = 0;
                pg3Var.a(m, false);
                pg3Var.e(te8Var.a, 0, 4, false);
                te8Var.N(0);
                if (te8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.f = of4Var;
    }

    public final te8 g(pg3 pg3Var) {
        int i = this.l;
        te8 te8Var = this.d;
        byte[] bArr = te8Var.a;
        if (i > bArr.length) {
            te8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            te8Var.N(0);
        }
        te8Var.M(this.l);
        pg3Var.d(te8Var.a, 0, this.l, false);
        return te8Var;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
