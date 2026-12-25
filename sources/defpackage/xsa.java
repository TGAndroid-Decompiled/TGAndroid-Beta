package defpackage;
public final class xsa extends w13 {
    public Object a;
    public final ysa b;
    public int c;

    public xsa(ysa ysaVar, w13 w13Var) {
        super(w13Var);
        this.b = ysaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
