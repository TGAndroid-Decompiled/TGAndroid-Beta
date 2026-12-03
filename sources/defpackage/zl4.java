package defpackage;
public final class zl4 extends ulb implements bv4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public zl4(Object obj, Object obj2, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zl4((am4) this.c, (mga) obj2, xy2Var, (byte) 0);
            case 1:
                return new zl4((npa) this.c, (bfa) obj2, xy2Var, (byte) 1);
            default:
                return new zl4((d5d) obj2, xy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
            case 0:
                return ((zl4) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
            case 1:
                return ((zl4) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((zl4) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public zl4(d5d d5dVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.a = (byte) 2;
        this.d = d5dVar;
    }
}
