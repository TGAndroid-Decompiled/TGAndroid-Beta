package defpackage;
public final class yi9 extends rz2 {
    public jq7 a;
    public Object b;
    public final zi9 c;
    public int d;

    public yi9(zi9 zi9Var, rz2 rz2Var) {
        super(rz2Var);
        this.c = zi9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
