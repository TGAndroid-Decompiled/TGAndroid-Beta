package defpackage;
public final class xh4 extends vy2 {
    public yh4 a;
    public Object b;
    public Object c;
    public ji4 d;
    public Object e;
    public final yh4 f;
    public int h;

    public xh4(yh4 yh4Var, vy2 vy2Var) {
        super(vy2Var);
        this.f = yh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
