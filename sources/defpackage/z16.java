package defpackage;
public final class z16 extends wm9 implements ew4 {
    public uu7 b;
    public ij2 c;
    public byte d;
    public Object e;
    public final d26 f;

    public z16(qz2 qz2Var, d26 d26Var) {
        super(2, qz2Var);
        this.f = d26Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        z16 z16Var = new z16(qz2Var, this.f);
        z16Var.e = obj;
        return z16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((z16) create((dha) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z16.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
