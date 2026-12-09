package defpackage;
public final class xha extends hz2 {
    public Object a;
    public final yha b;
    public int c;

    public xha(yha yhaVar, hz2 hz2Var) {
        super(hz2Var);
        this.b = yhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
