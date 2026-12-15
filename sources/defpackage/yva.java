package defpackage;
public final class yva extends rz2 {
    public Object a;
    public jq7 b;
    public Object c;
    public final bwa d;
    public int e;

    public yva(bwa bwaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = bwaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
