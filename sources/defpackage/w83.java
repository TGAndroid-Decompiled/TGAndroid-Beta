package defpackage;
public final class w83 extends oib implements ft4 {
    public va9 a;
    public byte b;
    public Object c;
    public final va9 d;
    public final x83 e;
    public final Object f;
    public final boolean h;

    public w83(va9 va9Var, x83 x83Var, Object obj, boolean z, ix2 ix2Var) {
        super(2, ix2Var);
        this.d = va9Var;
        this.e = x83Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        w83 w83Var = new w83(this.d, this.e, this.f, this.h, ix2Var);
        w83Var.c = obj;
        return w83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((w83) create((le4) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
