package defpackage;
public final class xy5 extends ulb implements bv4 {
    public Object a;
    public final fp8 b;
    public final Long c;

    public xy5(fp8 fp8Var, Long l, xy2 xy2Var) {
        super(2, xy2Var);
        this.b = fp8Var;
        this.c = l;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        xy5 xy5Var = new xy5(this.b, this.c, xy2Var);
        xy5Var.a = obj;
        return xy5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        gfc gfcVar = gfc.a;
        ((xy5) create((tn7) obj, (xy2) obj2)).invokeSuspend(gfcVar);
        return gfcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        tn7 tn7Var = (tn7) this.a;
        tn7Var.getClass();
        tn7Var.d(this.b, this.c);
        return gfc.a;
    }
}
