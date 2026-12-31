package defpackage;
public final class w74 implements mb6, e37 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w74(int i, ml8 ml8Var, ml8 ml8Var2) {
        this.a = i;
        this.b = ml8Var;
        this.c = ml8Var2;
    }

    @Override
    public final void a(l07 l07Var, int i) {
        ((i37) this.b).S(l07Var, i, this.a, (f37) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        ll8 ll8Var = (ll8) obj;
        byte b = this.a;
        ll8Var.k(b);
        ll8Var.A(b, (ml8) this.b, (ml8) this.c);
    }

    public w74(i37 i37Var, int i, f37 f37Var) {
        this.b = i37Var;
        this.a = i;
        this.c = f37Var;
    }
}
