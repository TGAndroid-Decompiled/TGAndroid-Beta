package defpackage;
public final class ysa extends rz2 {
    public zsa a;
    public Object b;
    public final zsa c;
    public int d;

    public ysa(zsa zsaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = zsaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
