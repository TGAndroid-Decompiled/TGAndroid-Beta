package defpackage;
public final class yd6 extends y1 {
    public final xd6 a = new pp6();
    public final int b;
    public boolean c;

    public yd6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (this.c) {
            rl0 rl0Var2 = (rl0) ((pp6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final cn2 h(js3 js3Var) {
        boolean z = false;
        if (js3Var.h) {
            if (((pp6) this.a.c) != null) {
                rl0 e = js3Var.h().e();
                this.c = ((e instanceof l68) || (e instanceof xd6)) ? true : true;
                return cn2.a(js3Var.e);
            }
            return null;
        }
        int i = js3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cn2(-1, js3Var.c + i2, false);
        }
        return null;
    }
}
