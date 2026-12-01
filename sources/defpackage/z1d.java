package defpackage;

import java.math.RoundingMode;
public final class z1d implements u3a {
    public final ct9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public z1d(ct9 ct9Var, int i, long j, long j2) {
        this.a = ct9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ct9Var.c;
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
    public final t3a e(long j) {
        ct9 ct9Var = this.a;
        long j2 = (ct9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = mhc.j(j2, 0L, j3);
        int i = ct9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        w3a w3aVar = new w3a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new t3a(w3aVar, new w3a(i(j6), (i * j6) + j5));
        }
        return new t3a(w3aVar, w3aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = mhc.a;
        return mhc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
