package defpackage;
public final class zm6 extends an6 implements kg6 {
    public final ng6 e;
    public final px7 f;

    public zm6(px7 px7Var, ng6 ng6Var, b78 b78Var) {
        super(px7Var, b78Var);
        this.f = px7Var;
        this.e = ng6Var;
    }

    @Override
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        ng6 ng6Var2 = this.e;
        eg6 eg6Var = ng6Var2.m().b;
        if (eg6Var == eg6.a) {
            this.f.h(this.a);
            return;
        }
        eg6 eg6Var2 = null;
        while (eg6Var2 != eg6Var) {
            a(e());
            eg6Var2 = eg6Var;
            eg6Var = ng6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(ng6 ng6Var) {
        if (this.e == ng6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(eg6.d) >= 0) {
            return true;
        }
        return false;
    }
}
