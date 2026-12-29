package defpackage;
public final class wja extends lqb implements lx4 {
    public gx5 a;
    public yja b;
    public vja c;
    public en4 d;
    public sja e;
    public cla f;
    public byte h;
    public final yja n;
    public final sja r;

    public wja(yja yjaVar, sja sjaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = yjaVar;
        this.r = sjaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new wja(this.n, this.r, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((wja) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wja.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
