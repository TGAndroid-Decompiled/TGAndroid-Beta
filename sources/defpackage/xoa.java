package defpackage;

import java.util.List;
public final class xoa implements n84 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public p84 f;
    public o4c g;

    public xoa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            wtb.g();
            return 0;
        }
        o4c o4cVar = this.g;
        o4cVar.getClass();
        int f = o4cVar.f(o84Var, 1024, true);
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
    public final boolean c(o84 o84Var) {
        boolean z;
        int i = this.b;
        int i2 = this.a;
        if (i2 != -1 && i != -1) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        b08 b08Var = new b08(i);
        ((lb3) o84Var).d(b08Var.a, 0, i, false);
        if (b08Var.H() == i2) {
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.f = p84Var;
        o4c e0 = p84Var.e0(1024, 4);
        this.g = e0;
        hp4 hp4Var = new hp4();
        String str = this.c;
        hp4Var.r = lh7.n(str);
        hp4Var.s = lh7.n(str);
        mqb.v(hp4Var, e0);
        this.f.D();
        this.f.m0(new Object());
        this.e = (byte) 1;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
