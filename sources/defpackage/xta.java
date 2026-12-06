package defpackage;
public final class xta extends cz2 {
    public qo7 a;
    public boolean b;
    public Object c;
    public final zta d;
    public int e;

    public xta(zta ztaVar, bz2 bz2Var) {
        super(bz2Var);
        this.d = ztaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
