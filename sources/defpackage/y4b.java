package defpackage;

import java.util.List;
public final class y4b implements rf4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public tf4 f;
    public llc g;

    public y4b(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            qac.e();
            return 0;
        }
        llc llcVar = this.g;
        llcVar.getClass();
        int f = llcVar.f(sf4Var, 1024, true);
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
    public final boolean c(sf4 sf4Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        yd8 yd8Var = new yd8(i);
        ((vg3) sf4Var).h(yd8Var.a, 0, i, false);
        if (yd8Var.H() == i2) {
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
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
        llc m1 = tf4Var.m1(1024, 4);
        this.g = m1;
        fx4 fx4Var = new fx4();
        String str = this.c;
        fx4Var.r = lt7.n(str);
        fx4Var.s = lt7.n(str);
        bxb.t(fx4Var, m1);
        this.f.Z();
        this.f.z1(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
