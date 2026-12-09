package defpackage;
public final class vua extends lob implements tv4 {
    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new lob(2, gz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        whc whcVar = whc.a;
        ((vua) create((xp4) obj, (gz2) obj2)).invokeSuspend(whcVar);
        return whcVar;
    }
}
