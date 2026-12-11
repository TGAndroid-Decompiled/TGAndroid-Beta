package defpackage;
public final class vx2 extends zh0 {
    public final int F;
    public final long G;
    public final x41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public vx2(o93 o93Var, u93 u93Var, sr4 sr4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, x41 x41Var) {
        super(o93Var, u93Var, sr4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = x41Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        m0a[] m0aVarArr;
        long j;
        jj2 jj2Var = this.y;
        jj2Var.getClass();
        if (this.I == 0) {
            long j2 = this.G;
            for (m0a m0aVar : (m0a[]) jj2Var.c) {
                if (m0aVar.I != j2) {
                    m0aVar.I = j2;
                    m0aVar.C = true;
                }
            }
            x41 x41Var = this.H;
            long j3 = this.w;
            long j4 = -9223372036854775807L;
            if (j3 == -9223372036854775807L) {
                j = -9223372036854775807L;
            } else {
                j = j3 - this.G;
            }
            long j5 = this.x;
            if (j5 != -9223372036854775807L) {
                j4 = j5 - this.G;
            }
            x41Var.b(jj2Var, j, j4);
        }
        try {
            u93 b = this.b.b(this.I);
            hab habVar = this.r;
            kd3 kd3Var = new kd3(habVar, b.e, habVar.open(b));
            while (!this.J) {
                int b2 = this.H.a.b(kd3Var, x41.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            sr4 sr4Var = this.d;
            String str = sr4Var.s;
            int i = sr4Var.V;
            int i2 = sr4Var.W;
            if (tl7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                dac Q = jj2Var.Q(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    Q.e(0, new o58());
                    Q.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.I = kd3Var.d - this.b.e;
            hqe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            hqe.a(this.r);
            throw th;
        }
    }

    @Override
    public final long b() {
        return this.s + this.F;
    }

    @Override
    public final void c() {
        this.J = true;
    }

    @Override
    public final boolean d() {
        return this.K;
    }
}
