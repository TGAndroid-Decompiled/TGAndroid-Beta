package defpackage;

import java.util.List;
public final class wo4 implements wb4 {
    public yb4 f;
    public axe g;
    public jm7 i;
    public yo4 j;
    public int k;
    public int l;
    public vo4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final z68 b = new z68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final o31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.xb4 r32, defpackage.o31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo4.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        sd3 sd3Var = (sd3) xb4Var;
        clh.a(sd3Var, false, false);
        z68 z68Var = new z68(4);
        sd3Var.i(z68Var.a, 0, 4, false);
        if (z68Var.C() != 1716281667) {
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
            vo4 vo4Var = this.m;
            if (vo4Var != null) {
                vo4Var.d(j2);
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
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
        this.g = yb4Var.X0(0, 1);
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
