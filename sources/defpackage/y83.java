package defpackage;
public final class y83 extends ix2 {
    public ad9 a;
    public Object b;
    public final a93 c;
    public int d;

    public y83(a93 a93Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
