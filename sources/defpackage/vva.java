package defpackage;
public final class vva extends rz2 {
    public Object a;
    public gq7 b;
    public Object c;
    public final yva d;
    public int e;

    public vva(yva yvaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = yvaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
