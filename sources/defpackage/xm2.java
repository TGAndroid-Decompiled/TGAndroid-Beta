package defpackage;
public final class xm2 implements o9a {
    public final o9a a;
    public final boolean b;
    public boolean c;
    public final ym2 d;

    public xm2(ym2 ym2Var, o9a o9aVar, boolean z) {
        this.d = ym2Var;
        this.a = o9aVar;
        this.b = z;
    }

    @Override
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        if (this.b) {
            return (a & (-3)) | 4;
        }
        return a;
    }

    @Override
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        ym2 ym2Var = this.d;
        if (ym2Var.a()) {
            return -3;
        }
        boolean z = ym2Var.x;
        o9a o9aVar = this.a;
        if (z) {
            int b = o9aVar.b(bb4Var, xd3Var, i);
            if (b == -5) {
                ym2.d(bb4Var, ym2Var.r, ym2Var.s);
                return -5;
            }
            return b;
        } else if (this.c) {
            xd3Var.setFlags(4);
            return -4;
        } else {
            long v = ym2Var.v();
            int b2 = o9aVar.b(bb4Var, xd3Var, i);
            if (ym2Var.n != -9223372036854775807L && b2 != -3) {
                ym2Var.n = -9223372036854775807L;
            }
            if (b2 == -5) {
                ym2.d(bb4Var, ym2Var.r, ym2Var.s);
                return -5;
            }
            long j = ym2Var.s;
            if (j != Long.MIN_VALUE && ((b2 == -4 && xd3Var.e >= j) || (b2 == -3 && v == Long.MIN_VALUE && !xd3Var.d))) {
                xd3Var.clear();
                xd3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return b2;
        }
    }

    @Override
    public final void g() {
        this.a.g();
    }

    @Override
    public final boolean k() {
        if (!this.d.a() && this.a.k()) {
            return true;
        }
        return false;
    }

    @Override
    public final int p(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.p(j);
    }
}
