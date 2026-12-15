package defpackage;
public final class xva extends spb implements ew4 {
    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new spb(2, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fjc fjcVar = fjc.a;
        ((xva) create((iq4) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        return fjcVar;
    }
}
