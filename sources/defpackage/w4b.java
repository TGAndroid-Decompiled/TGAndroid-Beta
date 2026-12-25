package defpackage;
public final class w4b extends bzb implements o15 {
    @Override
    public final v13 create(Object obj, v13 v13Var) {
        return new bzb(2, v13Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        etc etcVar = etc.a;
        ((w4b) create((hv4) obj, (v13) obj2)).invokeSuspend(etcVar);
        return etcVar;
    }
}
