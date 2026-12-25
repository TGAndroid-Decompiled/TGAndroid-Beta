package defpackage;
public final class z76 extends bzb implements o15 {
    public Object a;
    public final b09 b;
    public final Long c;

    public z76(b09 b09Var, Long l, v13 v13Var) {
        super(2, v13Var);
        this.b = b09Var;
        this.c = l;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        z76 z76Var = new z76(this.b, this.c, v13Var);
        z76Var.a = obj;
        return z76Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        etc etcVar = etc.a;
        ((z76) create((cx7) obj, (v13) obj2)).invokeSuspend(etcVar);
        return etcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        blf.b(obj);
        cx7 cx7Var = (cx7) this.a;
        cx7Var.getClass();
        cx7Var.d(this.b, this.c);
        return etc.a;
    }
}
