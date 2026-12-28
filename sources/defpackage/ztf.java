package defpackage;

import java.math.RoundingMode;
public final class ztf implements f7a {
    public final vn2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ztf(vn2 vn2Var, int i, long j, long j2) {
        this.a = vn2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / vn2Var.c;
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
    public final e7a f(long j) {
        vn2 vn2Var = this.a;
        long j2 = (vn2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = t7f.k(j2, 0L, j3);
        int i = vn2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        h7a h7aVar = new h7a(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new e7a(h7aVar, new h7a(i(j5), (i * j5) + j4));
        }
        return new e7a(h7aVar, h7aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = t7f.a;
        return t7f.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
