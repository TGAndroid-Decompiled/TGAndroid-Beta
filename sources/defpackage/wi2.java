package defpackage;

import java.math.RoundingMode;
public final class wi2 {
    public final ed0 a;
    public final x6c b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public wi2(int i, ed0 ed0Var, x6c x6cVar, boolean z) {
        int i2;
        int i3;
        int i4 = ed0Var.d;
        this.a = ed0Var;
        this.f = z;
        int a = ed0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        u1f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = ed0Var.c;
        String str = ghc.a;
        this.e = ghc.b0(i4, ed0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = x6cVar;
        if (a == 2) {
            i3 = i5 | 1650720768;
        } else {
            i3 = -1;
        }
        this.d = i3;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i4;
    }

    public final s3a a(int i) {
        return new s3a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final p3a b(long j) {
        if (this.l == 0) {
            s3a s3aVar = new s3a(0L, this.m);
            return new p3a(s3aVar, s3aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ghc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            s3a a = a(e);
            return new p3a(a, a);
        }
        s3a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new p3a(a2, a(i2));
        }
        return new p3a(a2, a2);
    }
}
