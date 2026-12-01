package defpackage;

import java.math.RoundingMode;
public final class w1d implements v1d {
    public final m94 a;
    public final c7c b;
    public final ct9 c;
    public final jq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public w1d(m94 m94Var, c7c c7cVar, ct9 ct9Var, String str, int i) {
        int i2;
        this.a = m94Var;
        this.b = c7cVar;
        this.c = ct9Var;
        int i3 = ct9Var.a;
        int i4 = ct9Var.b;
        int i5 = (ct9Var.d * i3) / 8;
        int i6 = ct9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            iq4 iq4Var = new iq4();
            iq4Var.r = pj7.n("audio/wav");
            iq4Var.s = pj7.n(str);
            iq4Var.i = i8;
            iq4Var.j = i8;
            iq4Var.t = max;
            iq4Var.M = i3;
            int i9 = ct9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            iq4Var.N = i2;
            iq4Var.O = i4;
            iq4Var.P = i;
            this.d = new jq4(iq4Var);
            return;
        }
        throw q28.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(ic3 ic3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(ic3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ct9 ct9Var = this.c;
        int i4 = ct9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ct9Var.b;
            String str = mhc.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + mhc.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        z1d z1dVar = new z1d(this.c, 1, i, j);
        this.a.f0(z1dVar);
        jq4 jq4Var = this.d;
        c7c c7cVar = this.b;
        c7cVar.g(jq4Var);
        c7cVar.d(z1dVar.e);
    }
}
