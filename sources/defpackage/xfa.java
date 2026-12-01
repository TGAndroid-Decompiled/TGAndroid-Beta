package defpackage;
public final class xfa extends ey2 {
    public Object a;
    public final yfa b;
    public int c;

    public xfa(yfa yfaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = yfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
