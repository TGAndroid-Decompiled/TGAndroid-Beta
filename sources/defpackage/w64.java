package defpackage;
public final class w64 implements ha6, t17 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w64(int i, mj8 mj8Var, mj8 mj8Var2) {
        this.a = i;
        this.b = mj8Var;
        this.c = mj8Var2;
    }

    @Override
    public final void a(cz6 cz6Var, int i) {
        ((x17) this.b).S(cz6Var, i, this.a, (u17) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        lj8 lj8Var = (lj8) obj;
        byte b = this.a;
        lj8Var.f(b);
        lj8Var.A(b, (mj8) this.b, (mj8) this.c);
    }

    public w64(x17 x17Var, int i, u17 u17Var) {
        this.b = x17Var;
        this.a = i;
        this.c = u17Var;
    }
}
