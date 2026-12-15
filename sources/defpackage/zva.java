package defpackage;
public final class zva extends rz2 {
    public jq7 a;
    public boolean b;
    public Object c;
    public final bwa d;
    public int e;

    public zva(bwa bwaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = bwaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
