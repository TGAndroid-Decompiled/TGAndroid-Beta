package defpackage;
public final class w94 implements we6, t57 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w94(int i, oo8 oo8Var, oo8 oo8Var2) {
        this.a = i;
        this.b = oo8Var;
        this.c = oo8Var2;
    }

    @Override
    public final void a(c37 c37Var, int i) {
        ((x57) this.b).S(c37Var, i, this.a, (u57) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        no8 no8Var = (no8) obj;
        byte b = this.a;
        no8Var.k(b);
        no8Var.B(b, (oo8) this.b, (oo8) this.c);
    }

    public w94(x57 x57Var, int i, u57 u57Var) {
        this.b = x57Var;
        this.a = i;
        this.c = u57Var;
    }
}
