package defpackage;
public final class w83 extends ajb implements hu4 {
    public final byte a = 1;
    public byte b;
    public final a93 c;
    public Object d;
    public final Object e;
    public final Object f;

    public w83(cd9 cd9Var, a93 a93Var, ad9 ad9Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.e = cd9Var;
        this.c = a93Var;
        this.f = ad9Var;
    }

    @Override
    public final hx2 create(hx2 hx2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new w83((cd9) obj2, a93Var, (ad9) obj, hx2Var);
            default:
                return new w83(a93Var, (ux2) obj2, (vu4) obj, hx2Var);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        hx2 hx2Var = (hx2) obj;
        switch (b) {
            case 0:
                return ((w83) create(hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((w83) create(hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public w83(a93 a93Var, ux2 ux2Var, vu4 vu4Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.c = a93Var;
        this.e = ux2Var;
        this.f = vu4Var;
    }
}
