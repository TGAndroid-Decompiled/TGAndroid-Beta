package defpackage;
public final class yl4 extends tlb implements zu4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public yl4(Object obj, Object obj2, wy2 wy2Var, byte b) {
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
                return new yl4((zl4) this.c, (lga) obj2, wy2Var, (byte) 0);
            case 1:
                return new yl4((mpa) this.c, (afa) obj2, wy2Var, (byte) 1);
            default:
                return new yl4((c5d) obj2, wy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((yl4) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
            case 1:
                return ((yl4) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((yl4) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public yl4(c5d c5dVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = c5dVar;
    }
}
