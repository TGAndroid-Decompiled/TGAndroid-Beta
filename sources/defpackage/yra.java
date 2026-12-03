package defpackage;
public final class yra extends yy2 {
    public zn7 a;
    public boolean b;
    public Object c;
    public final asa d;
    public int e;

    public yra(asa asaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = asaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
