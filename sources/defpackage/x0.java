package defpackage;
public final class x0 implements yjf {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        iu1 iu1Var = (iu1) this.c;
        x0 x0Var = (x0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        wu1 wu1Var = iu1Var.a;
        if (!booleanValue) {
            j41.b0(wu1Var).I(2131624012, rf6.M0(2131754296, null), rf6.M0(2131754297, null)).j();
            return;
        }
        wu1Var.getMessagesController().X4(true);
        j41.b0(wu1Var).P(2131623982, pm.I2(pm.S2(rf6.M0(2131745097, null), -1, 2, new xt1(iu1Var, (byte) 9), null), true)).k(true);
        x0Var.a(Boolean.TRUE);
    }

    @Override
    public final void a(java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0.a(java.lang.Object):void");
    }
}
