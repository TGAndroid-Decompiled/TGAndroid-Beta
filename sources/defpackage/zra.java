package defpackage;
public final class zra extends ulb implements av4 {
    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new ulb(2, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        gfc gfcVar = gfc.a;
        ((zra) create((gp4) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        return gfcVar;
    }
}
