package defpackage;
public final class wva extends rz2 {
    public gq7 a;
    public boolean b;
    public Object c;
    public final yva d;
    public int e;

    public wva(yva yvaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = yvaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
