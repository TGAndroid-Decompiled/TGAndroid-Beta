package defpackage;
public final class wz5 extends wk9 implements jv4 {
    public ys7 b;
    public ni2 c;
    public byte d;
    public Object e;
    public final a06 f;

    public wz5(wy2 wy2Var, a06 a06Var) {
        super(2, wy2Var);
        this.f = a06Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        wz5 wz5Var = new wz5(wy2Var, this.f);
        wz5Var.e = obj;
        return wz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((wz5) create((afa) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
