package defpackage;
public final class yra extends tlb implements zu4 {
    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new tlb(2, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        ffc ffcVar = ffc.a;
        ((yra) create((fp4) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        return ffcVar;
    }
}
