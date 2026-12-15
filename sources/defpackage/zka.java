package defpackage;
public final class zka extends rz2 {
    public Object a;
    public final ala b;
    public int c;

    public zka(ala alaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = alaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
