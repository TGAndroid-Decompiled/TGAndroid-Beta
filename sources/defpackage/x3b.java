package defpackage;
public final class x3b extends w03 {
    public Object a;
    public lw7 b;
    public Object c;
    public final a4b d;
    public int e;

    public x3b(a4b a4bVar, v03 v03Var) {
        super(v03Var);
        this.d = a4bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
