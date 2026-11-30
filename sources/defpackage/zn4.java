package defpackage;
public final class zn4 extends jx2 {
    public un4 a;
    public Object b;
    public int c;
    public final un4 d;
    public Object e;

    public zn4(un4 un4Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = un4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
