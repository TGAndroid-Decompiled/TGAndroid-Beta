package defpackage;
public final class xc6 extends yc6 implements i66 {
    public final l66 e;
    public final cn7 f;

    public xc6(cn7 cn7Var, l66 l66Var, jv7 jv7Var) {
        super(cn7Var, jv7Var);
        this.f = cn7Var;
        this.e = l66Var;
    }

    @Override
    public final void b(l66 l66Var, b66 b66Var) {
        l66 l66Var2 = this.e;
        c66 c66Var = l66Var2.m().b;
        if (c66Var == c66.a) {
            this.f.h(this.a);
            return;
        }
        c66 c66Var2 = null;
        while (c66Var2 != c66Var) {
            a(e());
            c66Var2 = c66Var;
            c66Var = l66Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(l66 l66Var) {
        if (this.e == l66Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(c66.d) >= 0) {
            return true;
        }
        return false;
    }
}
