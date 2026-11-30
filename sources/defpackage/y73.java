package defpackage;
public final class y73 extends jx2 {
    public hba a;
    public Object b;
    public final hba c;
    public int d;

    public y73(hba hbaVar, jx2 jx2Var) {
        super(jx2Var);
        this.c = hbaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.m(this);
    }
}
