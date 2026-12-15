package defpackage;
public final class za3 extends spb implements ew4 {
    public final byte a;
    public byte b;
    public final jb3 c;

    public za3(jb3 jb3Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = jb3Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new za3(jb3Var, qz2Var, (byte) 0);
            default:
                return new za3(jb3Var, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((za3) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((za3) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
