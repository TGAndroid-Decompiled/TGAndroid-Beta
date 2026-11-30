package defpackage;
public final class zb6 extends ac6 implements k56 {
    public final n56 e;
    public final cm7 f;

    public zb6(cm7 cm7Var, n56 n56Var, fu7 fu7Var) {
        super(cm7Var, fu7Var);
        this.f = cm7Var;
        this.e = n56Var;
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        n56 n56Var2 = this.e;
        e56 e56Var = n56Var2.m().b;
        if (e56Var == e56.a) {
            this.f.h(this.a);
            return;
        }
        e56 e56Var2 = null;
        while (e56Var2 != e56Var) {
            a(e());
            e56Var2 = e56Var;
            e56Var = n56Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(n56 n56Var) {
        if (this.e == n56Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(e56.d) >= 0) {
            return true;
        }
        return false;
    }
}
