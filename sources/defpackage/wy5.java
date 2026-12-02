package defpackage;
public final class wy5 extends ulb implements av4 {
    public Object a;
    public final fp8 b;
    public final Long c;

    public wy5(fp8 fp8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = fp8Var;
        this.c = l;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        wy5 wy5Var = new wy5(this.b, this.c, wy2Var);
        wy5Var.a = obj;
        return wy5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        gfc gfcVar = gfc.a;
        ((wy5) create((tn7) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        return gfcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        k4f.b(obj);
        tn7 tn7Var = (tn7) this.a;
        tn7Var.getClass();
        tn7Var.d(this.b, this.c);
        return gfc.a;
    }
}
