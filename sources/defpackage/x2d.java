package defpackage;

import java.math.RoundingMode;
public final class x2d implements j4a {
    public final rt9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public x2d(rt9 rt9Var, int i, long j, long j2) {
        this.a = rt9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / rt9Var.c;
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
    public final i4a e(long j) {
        rt9 rt9Var = this.a;
        long j2 = (rt9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = gic.j(j2, 0L, j3);
        int i = rt9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        l4a l4aVar = new l4a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new i4a(l4aVar, new l4a(i(j6), (i * j6) + j5));
        }
        return new i4a(l4aVar, l4aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = gic.a;
        return gic.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
