package defpackage;
public final class yn4 extends jx2 {
    public Object a;
    public int b;
    public final rn4 c;
    public un4 d;

    public yn4(rn4 rn4Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = rn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
