package defpackage;
public final class xra extends xy2 {
    public Object a;
    public zn7 b;
    public Object c;
    public final asa d;
    public int e;

    public xra(asa asaVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = asaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
