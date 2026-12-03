package defpackage;
public final class xra extends yy2 {
    public Object a;
    public zn7 b;
    public Object c;
    public final asa d;
    public int e;

    public xra(asa asaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = asaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
