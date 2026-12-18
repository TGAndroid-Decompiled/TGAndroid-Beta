package defpackage;
public final class xp9 extends w03 {
    public lw7 a;
    public Object b;
    public final yp9 c;
    public int d;

    public xp9(yp9 yp9Var, w03 w03Var) {
        super(w03Var);
        this.c = yp9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
