package defpackage;
public final class wm6 extends xm6 implements hg6 {
    public final kg6 e;
    public final bx7 f;

    public wm6(bx7 bx7Var, kg6 kg6Var, n68 n68Var) {
        super(bx7Var, n68Var);
        this.f = bx7Var;
        this.e = kg6Var;
    }

    @Override
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        kg6 kg6Var2 = this.e;
        bg6 bg6Var = kg6Var2.m().b;
        if (bg6Var == bg6.a) {
            this.f.h(this.a);
            return;
        }
        bg6 bg6Var2 = null;
        while (bg6Var2 != bg6Var) {
            a(e());
            bg6Var2 = bg6Var;
            bg6Var = kg6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(kg6 kg6Var) {
        if (this.e == kg6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(bg6.d) >= 0) {
            return true;
        }
        return false;
    }
}
