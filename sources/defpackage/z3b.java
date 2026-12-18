package defpackage;
public final class z3b extends gyb implements l05 {
    @Override
    public final v03 create(Object obj, v03 v03Var) {
        return new gyb(2, v03Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fsc fscVar = fsc.a;
        ((z3b) create((eu4) obj, (v03) obj2)).invokeSuspend(fscVar);
        return fscVar;
    }
}
