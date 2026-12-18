package defpackage;
public final class y3b extends w03 {
    public lw7 a;
    public boolean b;
    public Object c;
    public final a4b d;
    public int e;

    public y3b(a4b a4bVar, v03 v03Var) {
        super(v03Var);
        this.d = a4bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
