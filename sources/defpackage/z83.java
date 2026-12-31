package defpackage;
public final class z83 extends ajb implements vu4 {
    public ad9 a;
    public byte b;
    public Object c;
    public final ad9 d;
    public final a93 e;
    public final Object f;
    public final boolean h;

    public z83(ad9 ad9Var, a93 a93Var, Object obj, boolean z, hx2 hx2Var) {
        super(2, hx2Var);
        this.d = ad9Var;
        this.e = a93Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        z83 z83Var = new z83(this.d, this.e, this.f, this.h, hx2Var);
        z83Var.c = obj;
        return z83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((z83) create((gg4) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
