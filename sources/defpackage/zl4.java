package defpackage;
public final class zl4 extends ulb implements av4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public zl4(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zl4((am4) this.c, (mga) obj2, wy2Var, (byte) 0);
            case 1:
                return new zl4((npa) this.c, (bfa) obj2, wy2Var, (byte) 1);
            default:
                return new zl4((d5d) obj2, wy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((zl4) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
            case 1:
                return ((zl4) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((zl4) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public zl4(d5d d5dVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = d5dVar;
    }
}
