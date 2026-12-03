package defpackage;
public final class vy5 extends tlb implements zu4 {
    public Object a;
    public final ep8 b;
    public final Long c;

    public vy5(ep8 ep8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = ep8Var;
        this.c = l;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        vy5 vy5Var = new vy5(this.b, this.c, wy2Var);
        vy5Var.a = obj;
        return vy5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        ffc ffcVar = ffc.a;
        ((vy5) create((sn7) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        return ffcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        sn7 sn7Var = (sn7) this.a;
        sn7Var.getClass();
        sn7Var.d(this.b, this.c);
        return ffc.a;
    }
}
