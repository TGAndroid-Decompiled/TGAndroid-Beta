package defpackage;

import java.math.RoundingMode;
public final class zid implements iga {
    public final qq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public zid(qq2 qq2Var, int i, long j, long j2) {
        this.a = qq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / qq2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final hga f(long j) {
        qq2 qq2Var = this.a;
        long j2 = (qq2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = swc.k(j2, 0L, j3);
        int i = qq2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        kga kgaVar = new kga(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new hga(kgaVar, new kga(i(j5), (i * j5) + j4));
        }
        return new hga(kgaVar, kgaVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = swc.a;
        return swc.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
