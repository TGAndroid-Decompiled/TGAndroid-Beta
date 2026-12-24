package defpackage;
public final class ya3 extends lsb implements ow4 {
    public final byte a;
    public byte b;
    public boolean c;
    public final eb3 d;
    public final int e;
    public Object f;

    public ya3(eb3 eb3Var, int i, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.d = eb3Var;
        this.e = i;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        int i = this.e;
        eb3 eb3Var = this.d;
        switch (b) {
            case 0:
                ya3 ya3Var = new ya3(eb3Var, i, nz2Var, (byte) 0);
                ya3Var.c = ((Boolean) obj).booleanValue();
                return ya3Var;
            default:
                ya3 ya3Var2 = new ya3(eb3Var, i, nz2Var, (byte) 1);
                ya3Var2.c = ((Boolean) obj).booleanValue();
                return ya3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((ya3) create(bool, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((ya3) create(bool, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
