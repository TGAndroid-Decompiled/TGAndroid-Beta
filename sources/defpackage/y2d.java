package defpackage;

import java.math.RoundingMode;
public final class y2d implements k4a {
    public final st9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y2d(st9 st9Var, int i, long j, long j2) {
        this.a = st9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / st9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final j4a e(long j) {
        st9 st9Var = this.a;
        long j2 = (st9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = hic.j(j2, 0L, j3);
        int i = st9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        m4a m4aVar = new m4a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new j4a(m4aVar, new m4a(i(j6), (i * j6) + j5));
        }
        return new j4a(m4aVar, m4aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = hic.a;
        return hic.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
