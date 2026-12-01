package defpackage;

import java.math.RoundingMode;
public final class y1d implements t3a {
    public final bt9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y1d(bt9 bt9Var, int i, long j, long j2) {
        this.a = bt9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / bt9Var.c;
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
    public final s3a e(long j) {
        bt9 bt9Var = this.a;
        long j2 = (bt9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = jhc.j(j2, 0L, j3);
        int i = bt9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        v3a v3aVar = new v3a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new s3a(v3aVar, new v3a(i(j6), (i * j6) + j5));
        }
        return new s3a(v3aVar, v3aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = jhc.a;
        return jhc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
