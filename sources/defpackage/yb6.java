package defpackage;
public final class yb6 extends y1 {
    public final xb6 a = new pn6();
    public final int b;
    public boolean c;

    public yb6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(ll0 ll0Var) {
        if (this.c) {
            ll0 ll0Var2 = (ll0) ((pn6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final ll0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final lm2 h(tr3 tr3Var) {
        boolean z = false;
        if (tr3Var.h) {
            if (((pn6) this.a.c) != null) {
                ll0 e = tr3Var.h().e();
                this.c = ((e instanceof n48) || (e instanceof xb6)) ? true : true;
                return lm2.a(tr3Var.e);
            }
            return null;
        }
        int i = tr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new lm2(-1, tr3Var.c + i2, false);
        }
        return null;
    }
}
