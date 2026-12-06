package defpackage;
public final class wta extends cz2 {
    public Object a;
    public qo7 b;
    public Object c;
    public final zta d;
    public int e;

    public wta(zta ztaVar, bz2 bz2Var) {
        super(bz2Var);
        this.d = ztaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
