package defpackage;
public final class vw5 extends yib implements kt4 {
    public Object a;
    public final lm8 b;
    public final Long c;

    public vw5(lm8 lm8Var, Long l, fy2 fy2Var) {
        super(2, fy2Var);
        this.b = lm8Var;
        this.c = l;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        vw5 vw5Var = new vw5(this.b, this.c, fy2Var);
        vw5Var.a = obj;
        return vw5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        icc iccVar = icc.a;
        ((vw5) create((wl7) obj, (fy2) obj2)).invokeSuspend(iccVar);
        return iccVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        w0f.b(obj);
        wl7 wl7Var = (wl7) this.a;
        wl7Var.getClass();
        wl7Var.d(this.b, this.c);
        return icc.a;
    }
}
