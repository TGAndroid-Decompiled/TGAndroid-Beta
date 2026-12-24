package defpackage;
public final class yg6 extends zg6 implements ja6 {
    public final ma6 e;
    public final hr7 f;

    public yg6(hr7 hr7Var, ma6 ma6Var, p08 p08Var) {
        super(hr7Var, p08Var);
        this.f = hr7Var;
        this.e = ma6Var;
    }

    @Override
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        ma6 ma6Var2 = this.e;
        da6 da6Var = ma6Var2.m().b;
        if (da6Var == da6.a) {
            this.f.h(this.a);
            return;
        }
        da6 da6Var2 = null;
        while (da6Var2 != da6Var) {
            a(e());
            da6Var2 = da6Var;
            da6Var = ma6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(ma6 ma6Var) {
        if (this.e == ma6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(da6.d) >= 0) {
            return true;
        }
        return false;
    }
}
