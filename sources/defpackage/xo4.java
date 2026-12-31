package defpackage;
public final class xo4 extends ix2 {
    public Object a;
    public int b;
    public final yo4 c;
    public Object d;
    public uo4 e;

    public xo4(yo4 yo4Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = yo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.o(null, this);
    }
}
