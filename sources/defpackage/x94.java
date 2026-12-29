package defpackage;
public final class x94 implements af6, b77 {
    public final byte a;
    public final Object b;
    public final Object c;

    public x94(int i, gq8 gq8Var, gq8 gq8Var2) {
        this.a = i;
        this.b = gq8Var;
        this.c = gq8Var2;
    }

    @Override
    public final void a(j47 j47Var, int i) {
        ((f77) this.b).S(j47Var, i, this.a, (c77) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        fq8 fq8Var = (fq8) obj;
        byte b = this.a;
        fq8Var.k(b);
        fq8Var.B(b, (gq8) this.b, (gq8) this.c);
    }

    public x94(f77 f77Var, int i, c77 c77Var) {
        this.b = f77Var;
        this.a = i;
        this.c = c77Var;
    }
}
