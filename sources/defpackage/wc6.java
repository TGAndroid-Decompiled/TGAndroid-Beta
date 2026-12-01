package defpackage;
public final class wc6 extends xc6 implements h66 {
    public final k66 e;
    public final bn7 f;

    public wc6(bn7 bn7Var, k66 k66Var, gv7 gv7Var) {
        super(bn7Var, gv7Var);
        this.f = bn7Var;
        this.e = k66Var;
    }

    @Override
    public final void b(k66 k66Var, a66 a66Var) {
        k66 k66Var2 = this.e;
        b66 b66Var = k66Var2.m().b;
        if (b66Var == b66.a) {
            this.f.h(this.a);
            return;
        }
        b66 b66Var2 = null;
        while (b66Var2 != b66Var) {
            a(e());
            b66Var2 = b66Var;
            b66Var = k66Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(k66 k66Var) {
        if (this.e == k66Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(b66.d) >= 0) {
            return true;
        }
        return false;
    }
}
