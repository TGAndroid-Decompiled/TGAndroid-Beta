package defpackage;
public final class y9a extends y13 {
    public qra a;
    public wx7 b;
    public Object c;
    public final qra d;
    public int e;

    public y9a(qra qraVar, y13 y13Var) {
        super(y13Var);
        this.d = qraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a0(this);
    }
}
