package defpackage;
public final class wha extends lob implements tv4 {
    public aw5 a;
    public yha b;
    public vha c;
    public sl4 d;
    public sha e;
    public bja f;
    public byte h;
    public final yha n;
    public final sha r;

    public wha(yha yhaVar, sha shaVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.n = yhaVar;
        this.r = shaVar;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new wha(this.n, this.r, gz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((wha) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wha.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
