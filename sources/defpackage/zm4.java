package defpackage;
public final class zm4 extends lsb implements ow4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public zm4(Object obj, Object obj2, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zm4((an4) this.c, (fma) obj2, nz2Var, (byte) 0);
            case 1:
                return new zm4((cva) this.c, (ska) obj2, nz2Var, (byte) 1);
            default:
                return new zm4((yja) obj2, nz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((zm4) create(i03Var, nz2Var)).invokeSuspend(emcVar);
            case 1:
                return ((zm4) create(i03Var, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((zm4) create(i03Var, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public zm4(yja yjaVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.a = (byte) 2;
        this.d = yjaVar;
    }
}
