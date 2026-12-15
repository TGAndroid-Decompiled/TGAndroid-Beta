package defpackage;
public final class zva extends rz2 {
    public Object a;
    public kq7 b;
    public Object c;
    public final cwa d;
    public int e;

    public zva(cwa cwaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = cwaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
