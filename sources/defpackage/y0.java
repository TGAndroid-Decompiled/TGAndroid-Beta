package defpackage;
public final class y0 implements rfc {
    public final byte a;
    public final Object b;
    public final Object c;

    public y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        jv1 jv1Var = (jv1) this.c;
        y0 y0Var = (y0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zv1 zv1Var = jv1Var.a;
        if (!booleanValue) {
            d41.b0(zv1Var).I(2131624012, nd6.M0(2131754304, null), nd6.M0(2131754305, null)).j();
            return;
        }
        zv1Var.getMessagesController().T4(true);
        d41.b0(zv1Var).P(2131623982, hm.D2(hm.N2(nd6.M0(2131745270, null), -1, 2, new su1(jv1Var, (byte) 8), null), true)).k(true);
        y0Var.a(Boolean.TRUE);
    }

    @Override
    public final void a(java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0.a(java.lang.Object):void");
    }
}
