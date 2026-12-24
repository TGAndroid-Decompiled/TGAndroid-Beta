package defpackage;
public final class xta extends y13 {
    public Object a;
    public final yta b;
    public int c;

    public xta(yta ytaVar, y13 y13Var) {
        super(y13Var);
        this.b = ytaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
