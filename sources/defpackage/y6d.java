package defpackage;

import java.math.RoundingMode;
public final class y6d implements u7a {
    public final bx9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y6d(bx9 bx9Var, int i, long j, long j2) {
        this.a = bx9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / bx9Var.c;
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
    public final t7a f(long j) {
        bx9 bx9Var = this.a;
        long j2 = (bx9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = gmc.j(j2, 0L, j3);
        int i = bx9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        w7a w7aVar = new w7a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new t7a(w7aVar, new w7a(i(j6), (i * j6) + j5));
        }
        return new t7a(w7aVar, w7aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = gmc.a;
        return gmc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
