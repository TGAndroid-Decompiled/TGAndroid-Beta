package defpackage;
public final class y93 extends hz2 {
    public uga a;
    public Object b;
    public final uga c;
    public int d;

    public y93(uga ugaVar, hz2 hz2Var) {
        super(hz2Var);
        this.c = ugaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(this);
    }
}
