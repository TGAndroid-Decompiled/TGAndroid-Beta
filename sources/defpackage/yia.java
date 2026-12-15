package defpackage;
public final class yia extends spb implements ew4 {
    public uw5 a;
    public aja b;
    public xia c;
    public gm4 d;
    public uia e;
    public eka f;
    public byte h;
    public final aja n;
    public final uia r;

    public yia(aja ajaVar, uia uiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = ajaVar;
        this.r = uiaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new yia(this.n, this.r, qz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((yia) create((l03) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yia.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
