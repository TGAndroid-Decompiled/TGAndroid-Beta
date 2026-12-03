package defpackage;

import java.util.List;
public final class yp4 implements ea4 {
    public final c38 a = new c38(4);
    public final c38 b = new c38(9);
    public final c38 c = new c38(11);
    public final c38 d = new c38();
    public final wz9 e;
    public ga4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public w40 o;
    public jmc p;

    public yp4() {
        ?? b43Var = new b43(new qq3());
        b43Var.b = -9223372036854775807L;
        b43Var.c = new long[0];
        b43Var.d = new long[0];
        this.e = b43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.fa4 r34, defpackage.t21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp4.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        c38 c38Var = this.a;
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(c38Var.a, 0, 3, false);
        c38Var.N(0);
        if (c38Var.D() == 4607062) {
            bd3Var.d(c38Var.a, 0, 2, false);
            c38Var.N(0);
            if ((c38Var.H() & 250) == 0) {
                bd3Var.d(c38Var.a, 0, 4, false);
                c38Var.N(0);
                int m = c38Var.m();
                bd3Var.f = 0;
                bd3Var.a(m, false);
                bd3Var.d(c38Var.a, 0, 4, false);
                c38Var.N(0);
                if (c38Var.m() == 0) {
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
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
    }

    public final c38 g(bd3 bd3Var) {
        int i = this.l;
        c38 c38Var = this.d;
        byte[] bArr = c38Var.a;
        if (i > bArr.length) {
            c38Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            c38Var.N(0);
        }
        c38Var.M(this.l);
        bd3Var.c(c38Var.a, 0, this.l, false);
        return c38Var;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
