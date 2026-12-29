package defpackage;
public final class x0 implements ubf {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        kv1 kv1Var = (kv1) this.c;
        x0 x0Var = (x0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        yv1 yv1Var = kv1Var.a;
        if (!booleanValue) {
            v41.b0(yv1Var).I(2131624012, fj6.M0(2131754296, null), fj6.M0(2131754297, null)).j();
            return;
        }
        yv1Var.getMessagesController().X4(true);
        v41.b0(yv1Var).P(2131623982, nm.I2(nm.S2(fj6.M0(2131745097, null), -1, 2, new vu1(kv1Var, (byte) 9), null), true)).k(true);
        x0Var.a(Boolean.TRUE);
    }

    @Override
    public final void a(java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0.a(java.lang.Object):void");
    }
}
