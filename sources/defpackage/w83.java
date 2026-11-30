package defpackage;
public final class w83 extends vjb implements ws4 {
    public final byte a = 1;
    public byte b;
    public final a93 c;
    public Object d;
    public final Object e;
    public final Object f;

    public w83(ec9 ec9Var, a93 a93Var, cc9 cc9Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.e = ec9Var;
        this.c = a93Var;
        this.f = cc9Var;
    }

    @Override
    public final kx2 create(kx2 kx2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new w83((ec9) obj2, a93Var, (cc9) obj, kx2Var);
            default:
                return new w83(a93Var, (xx2) obj2, (kt4) obj, kx2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        kx2 kx2Var = (kx2) obj;
        switch (b) {
            case 0:
                return ((w83) create(kx2Var)).invokeSuspend(edcVar);
            default:
                return ((w83) create(kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public w83(a93 a93Var, xx2 xx2Var, kt4 kt4Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.c = a93Var;
        this.e = xx2Var;
        this.f = kt4Var;
    }
}
