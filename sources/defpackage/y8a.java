package defpackage;
public final class y8a extends w13 {
    public qqa a;
    public ix7 b;
    public Object c;
    public final qqa d;
    public int e;

    public y8a(qqa qqaVar, w13 w13Var) {
        super(w13Var);
        this.d = qqaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a0(this);
    }
}
