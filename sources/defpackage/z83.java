package defpackage;
public final class z83 extends vjb implements kt4 {
    public cc9 a;
    public byte b;
    public Object c;
    public final cc9 d;
    public final a93 e;
    public final Object f;
    public final boolean h;

    public z83(cc9 cc9Var, a93 a93Var, Object obj, boolean z, kx2 kx2Var) {
        super(2, kx2Var);
        this.d = cc9Var;
        this.e = a93Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        z83 z83Var = new z83(this.d, this.e, this.f, this.h, kx2Var);
        z83Var.c = obj;
        return z83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((z83) create((re4) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
