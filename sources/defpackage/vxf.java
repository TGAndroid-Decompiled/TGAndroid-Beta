package defpackage;

import java.math.RoundingMode;
public final class vxf implements b9a {
    public final wn2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public vxf(wn2 wn2Var, int i, long j, long j2) {
        this.a = wn2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / wn2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final a9a f(long j) {
        wn2 wn2Var = this.a;
        long j2 = (wn2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = lbf.k(j2, 0L, j3);
        int i = wn2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        d9a d9aVar = new d9a(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new a9a(d9aVar, new d9a(i(j5), (i * j5) + j4));
        }
        return new a9a(d9aVar, d9aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = lbf.a;
        return lbf.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
