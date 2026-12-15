package defpackage;

import java.util.List;
public final class zva implements za4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public bb4 f;
    public wbc g;

    public zva(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            irb.a();
            return 0;
        }
        wbc wbcVar = this.g;
        wbcVar.getClass();
        int f = wbcVar.f(ab4Var, 1024, true);
        if (f == -1) {
            this.e = (byte) 2;
            this.g.a(0L, 1, this.d, 0, null);
            this.d = 0;
            return 0;
        }
        this.d += f;
        return 0;
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        p68 p68Var = new p68(i);
        ((yd3) ab4Var).f(p68Var.a, 0, i, false);
        if (p68Var.H() == i2) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j != 0 && this.e != 1) {
            return;
        }
        this.e = (byte) 1;
        this.d = 0;
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
        wbc m0 = bb4Var.m0(1024, 4);
        this.g = m0;
        es4 es4Var = new es4();
        String str = this.c;
        es4Var.r = qm7.n(str);
        es4Var.s = qm7.n(str);
        c4c.v(es4Var, m0);
        this.f.C();
        this.f.w0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
