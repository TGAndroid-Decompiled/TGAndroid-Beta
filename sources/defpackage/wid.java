package defpackage;

import java.math.RoundingMode;
public final class wid implements vid {
    public final tf4 a;
    public final llc b;
    public final qq2 c;
    public final gx4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public wid(tf4 tf4Var, llc llcVar, qq2 qq2Var, String str, int i) {
        int i2;
        this.a = tf4Var;
        this.b = llcVar;
        this.c = qq2Var;
        int i3 = qq2Var.a;
        int i4 = qq2Var.b;
        int i5 = (qq2Var.d * i3) / 8;
        int i6 = qq2Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            fx4 fx4Var = new fx4();
            fx4Var.r = lt7.n("audio/wav");
            fx4Var.s = lt7.n(str);
            fx4Var.i = i8;
            fx4Var.j = i8;
            fx4Var.t = max;
            fx4Var.M = i3;
            int i9 = qq2Var.f;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            fx4Var.N = i2;
            fx4Var.O = i4;
            fx4Var.P = i;
            this.d = new gx4(fx4Var);
            return;
        }
        throw be8.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(vg3 vg3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(vg3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        qq2 qq2Var = this.c;
        int i4 = qq2Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = qq2Var.b;
            String str = swc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + swc.g0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
            this.h += i5;
            this.g = i7;
        }
        if (i <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override
    public final void c(int i, long j) {
        zid zidVar = new zid(this.c, 1, i, j);
        this.a.z1(zidVar);
        gx4 gx4Var = this.d;
        llc llcVar = this.b;
        llcVar.g(gx4Var);
        llcVar.d(zidVar.e);
    }
}
